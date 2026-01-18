'use client';

import { useState, useEffect } from 'react';

interface Budget {
  category: string;
  limit: number;
}

interface BudgetManagerProps {
  expenses: Array<{
    category: string;
    amount: number;
    date: string;
  }>;
}

export default function BudgetManager({ expenses }: BudgetManagerProps) {
  const [budgets, setBudgets] = useState<Budget[]>([]);
  const [newCategory, setNewCategory] = useState('Food');
  const [newLimit, setNewLimit] = useState('');

  const categories = ['Food', 'Transport', 'AWS/Tech', 'Entertainment', 'Utilities', 'Other'];

  useEffect(() => {
    const saved = localStorage.getItem('budgets');
    if (saved) {
      setBudgets(JSON.parse(saved));
    }
  }, []);

  const addBudget = () => {
    if (!newLimit) return;
    
    const updated = budgets.filter(b => b.category !== newCategory);
    updated.push({ category: newCategory, limit: parseFloat(newLimit) });
    
    setBudgets(updated);
    localStorage.setItem('budgets', JSON.stringify(updated));
    setNewLimit('');
  };

  const currentMonth = new Date().toISOString().slice(0, 7);
  const monthlyExpenses = expenses.filter(e => e.date.startsWith(currentMonth));

  return (
    <div className="bg-white dark:bg-gray-800 rounded-lg shadow-md p-6">
      <h2 className="text-xl font-semibold mb-4 text-gray-900 dark:text-white">
        🎯 Budget Manager
      </h2>
      
      {/* Add Budget */}
      <div className="flex gap-2 mb-4">
        <select
          value={newCategory}
          onChange={(e) => setNewCategory(e.target.value)}
          className="px-3 py-2 border rounded dark:bg-gray-700 dark:border-gray-600 dark:text-white"
        >
          {categories.map(cat => (
            <option key={cat} value={cat}>{cat}</option>
          ))}
        </select>
        <input
          type="number"
          placeholder="Budget limit"
          value={newLimit}
          onChange={(e) => setNewLimit(e.target.value)}
          className="px-3 py-2 border rounded flex-1 dark:bg-gray-700 dark:border-gray-600 dark:text-white"
        />
        <button
          onClick={addBudget}
          className="bg-blue-500 hover:bg-blue-600 text-white px-4 py-2 rounded transition-colors"
        >
          Set Budget
        </button>
      </div>

      {/* Budget Status */}
      <div className="space-y-3">
        {budgets.map(budget => {
          const spent = monthlyExpenses
            .filter(e => e.category === budget.category)
            .reduce((sum, e) => sum + e.amount, 0);
          
          const percentage = (spent / budget.limit) * 100;
          const isOverBudget = spent > budget.limit;
          
          return (
            <div key={budget.category} className="border rounded-lg p-3 dark:border-gray-600">
              <div className="flex justify-between items-center mb-2">
                <span className="font-medium text-gray-900 dark:text-white">
                  {budget.category}
                </span>
                <span className={`text-sm ${isOverBudget ? 'text-red-500' : 'text-gray-600 dark:text-gray-400'}`}>
                  R{spent.toFixed(2)} / R{budget.limit.toFixed(2)}
                </span>
              </div>
              <div className="w-full bg-gray-200 dark:bg-gray-700 rounded-full h-2">
                <div 
                  className={`h-2 rounded-full ${isOverBudget ? 'bg-red-500' : percentage > 80 ? 'bg-yellow-500' : 'bg-green-500'}`}
                  style={{ width: `${Math.min(percentage, 100)}%` }}
                ></div>
              </div>
              {isOverBudget && (
                <p className="text-red-500 text-sm mt-1">
                  ⚠️ Over budget by R{(spent - budget.limit).toFixed(2)}
                </p>
              )}
            </div>
          );
        })}
        {budgets.length === 0 && (
          <p className="text-gray-500 text-center py-4">
            Set your first budget above! 💰
          </p>
        )}
      </div>
    </div>
  );
}