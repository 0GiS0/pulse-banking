import { Bell } from 'lucide-react';

export default function Header({ title }) {
  return (
    <header className="h-16 bg-white shadow-sm flex items-center justify-between px-6 shrink-0">
      <h2 className="text-xl font-semibold text-gray-900">{title}</h2>

      <div className="flex items-center gap-4">
        <button className="relative text-gray-500 hover:text-gray-700 transition-colors">
          <Bell size={20} />
        </button>

        <div className="flex items-center gap-3">
          <div className="w-8 h-8 bg-blue-500 rounded-full flex items-center justify-center text-white text-sm font-medium">
            AG
          </div>
          <span className="text-sm font-medium text-gray-700">Ana García</span>
        </div>
      </div>
    </header>
  );
}
