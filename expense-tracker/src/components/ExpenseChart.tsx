'use client';

interface Expense {
  id: string;
  amount: number;
  description: string;
  category: string;
  date: string;
}

interface ExpenseChartProps {
  expenses: Expense[];
}

export default function ExpenseChart({ expenses }: ExpenseChartProps) {
  const categoryTotals = expenses.reduce((acc, expense) => {
    acc[expense.category] = (acc[expense.category] || 0) + expense.amount;
    return acc;
  }, {} as Record<string, number>);

  const total = Object.values(categoryTotals).reduce((sum, amount) => sum + amount, 0);

  const colors = {
    'Food': 'bg-red-500',
    'Transport': 'bg-blue-500',
    'AWS/Tech': 'bg-green-500',
    'Entertainment': 'bg-purple-500',
    'Utilities': 'bg-yellow-500',
    'Other': 'bg-gray-500'
  };

  return (
    <div className="bg-white dark:bg-gray-800 rounded-lg shadow-md p-6">
      <h2 className="text-xl font-semibold mb-4 text-gray-900 dark:text-white">
        📊 Spending by Category
      </h2>
      {Object.keys(categoryTotals).length === 0 ? (
        <p className="text-gray-500 text-center py-4">No data to display</p>
      ) : (
        <div className="space-y-3">
          {Object.entries(categoryTotals).map(([category, amount]) => {
            const percentage = total > 0 ? (amount / total) * 100 : 0;
            return (
              <div key={category} className="flex items-center justify-between">
                <div className="flex items-center gap-3 flex-1">
                  <div className={`w-4 h-4 rounded ${colors[category as keyof typeof colors] || 'bg-gray-500'}`}></div>
                  <span className="text-gray-900 dark:text-white">{category}</span>
                  <div className="flex-1 bg-gray-200 dark:bg-gray-700 rounded-full h-2 ml-3">
                    <div 
                      className={`h-2 rounded-full ${colors[category as keyof typeof colors] || 'bg-gray-500'}`}
                      style={{ width: `${percentage}%` }}
                    ></div>
                  </div>
                </div>
                <div className="text-right ml-3">
                  <p className="font-semibold text-gray-900 dark:text-white">R{amount.toFixed(2)}</p>
                  <p className="text-sm text-gray-500">{percentage.toFixed(1)}%</p>
                </div>
              </div>
            );
          })}
        </div>
      )}
    </div>
  );
}