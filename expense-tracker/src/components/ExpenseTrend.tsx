'use client';

interface Expense {
  id: string;
  amount: number;
  description: string;
  category: string;
  date: string;
}

interface ExpenseTrendProps {
  expenses: Expense[];
}

export default function ExpenseTrend({ expenses }: ExpenseTrendProps) {
  // Group expenses by date
  const dailyTotals = expenses.reduce((acc, expense) => {
    acc[expense.date] = (acc[expense.date] || 0) + expense.amount;
    return acc;
  }, {} as Record<string, number>);

  // Get last 7 days
  const last7Days = Array.from({ length: 7 }, (_, i) => {
    const date = new Date();
    date.setDate(date.getDate() - i);
    return date.toISOString().split('T')[0];
  }).reverse();

  const chartData = last7Days.map(date => ({
    date,
    amount: dailyTotals[date] || 0,
    label: new Date(date).toLocaleDateString('en-US', { weekday: 'short', month: 'short', day: 'numeric' })
  }));

  const maxAmount = Math.max(...chartData.map(d => d.amount), 100);

  return (
    <div className="bg-white dark:bg-gray-800 rounded-lg shadow-md p-6">
      <h2 className="text-xl font-semibold mb-4 text-gray-900 dark:text-white">
        📈 7-Day Spending Trend
      </h2>
      
      {chartData.every(d => d.amount === 0) ? (
        <p className="text-gray-500 text-center py-8">No expenses in the last 7 days</p>
      ) : (
        <div className="space-y-4">
          {/* Chart */}
          <div className="flex items-end justify-between h-40 bg-gray-50 dark:bg-gray-700 rounded-lg p-4">
            {chartData.map((day, index) => {
              const height = maxAmount > 0 ? (day.amount / maxAmount) * 120 : 0;
              return (
                <div key={day.date} className="flex flex-col items-center flex-1">
                  <div className="flex flex-col items-center justify-end h-32">
                    {day.amount > 0 && (
                      <div className="text-xs text-gray-600 dark:text-gray-400 mb-1">
                        R{day.amount.toFixed(0)}
                      </div>
                    )}
                    <div
                      className="bg-blue-500 rounded-t w-8 transition-all duration-300"
                      style={{ height: `${height}px` }}
                    ></div>
                  </div>
                  <div className="text-xs text-gray-600 dark:text-gray-400 mt-2 text-center">
                    {day.label.split(' ')[0]}
                  </div>
                </div>
              );
            })}
          </div>

          {/* Summary Stats */}
          <div className="grid grid-cols-3 gap-4 text-center">
            <div>
              <p className="text-2xl font-bold text-blue-500">
                R{chartData.reduce((sum, d) => sum + d.amount, 0).toFixed(2)}
              </p>
              <p className="text-sm text-gray-600 dark:text-gray-400">7-Day Total</p>
            </div>
            <div>
              <p className="text-2xl font-bold text-green-500">
                R{(chartData.reduce((sum, d) => sum + d.amount, 0) / 7).toFixed(2)}
              </p>
              <p className="text-sm text-gray-600 dark:text-gray-400">Daily Average</p>
            </div>
            <div>
              <p className="text-2xl font-bold text-purple-500">
                R{Math.max(...chartData.map(d => d.amount)).toFixed(2)}
              </p>
              <p className="text-sm text-gray-600 dark:text-gray-400">Highest Day</p>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}