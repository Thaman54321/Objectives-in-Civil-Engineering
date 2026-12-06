import { ArrowRight, X } from "lucide-react";
import { CivilSubject } from "../data/subjects";
import { SubjectIcon } from "./SubjectIcons";

interface SubjectModalProps {
  subject: CivilSubject | null;
  onClose: () => void;
  onStartConcrete: () => void;
}

export function SubjectModal({ subject, onClose, onStartConcrete }: SubjectModalProps) {
  if (!subject) return null;

  return (
    <div
      className="fixed inset-0 z-50 flex items-end sm:items-center justify-center bg-slate-950/50 backdrop-blur-sm p-0 sm:p-4"
      role="dialog"
      aria-modal="true"
      aria-labelledby="subject-modal-title"
    >
      <div className="w-full sm:max-w-lg bg-white rounded-t-3xl sm:rounded-2xl border border-slate-200 p-6 shadow-xl">
        <div className="w-10 h-1.5 bg-slate-200 rounded-full mx-auto mb-4 sm:hidden" aria-hidden="true" />

        <div className="flex items-start justify-between gap-4">
          <div className="flex items-center gap-3">
            <div className="w-11 h-11 rounded-xl bg-blue-50 text-blue-700 flex items-center justify-center shrink-0">
              <SubjectIcon subjectId={subject.id} className="w-5 h-5" />
            </div>
            <div>
              <h3 id="subject-modal-title" className="text-lg font-semibold text-slate-900">
                {subject.title}
              </h3>
              <p className="text-xs text-slate-500">
                Module Prepared · Question Bank Upcoming
              </p>
            </div>
          </div>

          <button
            type="button"
            onClick={onClose}
            aria-label="Close subject details"
            className="min-h-[44px] min-w-[44px] flex items-center justify-center rounded-xl text-slate-500 hover:bg-slate-100 hover:text-slate-900 transition-colors cursor-pointer"
          >
            <X className="w-5 h-5" />
          </button>
        </div>

        <p className="mt-4 text-sm leading-relaxed text-slate-600">
          {subject.description}
        </p>

        <div className="mt-5 pt-4 border-t border-slate-100">
          <div className="text-xs font-medium text-slate-500 mb-2">
            Planned Objective Topics
          </div>
          <p className="text-sm text-slate-800">
            {subject.topics.join(" · ")}
          </p>
        </div>

        <div className="mt-6 flex flex-col sm:flex-row gap-3">
          <button
            type="button"
            onClick={() => {
              onClose();
              onStartConcrete();
            }}
            className="w-full min-h-[48px] px-5 py-3 rounded-xl bg-blue-700 hover:bg-blue-800 text-white text-sm font-semibold flex items-center justify-center gap-2 transition-colors cursor-pointer whitespace-nowrap"
          >
            <span>Practice Concrete Technology Now</span>
            <ArrowRight className="w-4 h-4" />
          </button>
          <button
            type="button"
            onClick={onClose}
            className="w-full sm:w-auto min-h-[48px] px-5 py-3 rounded-xl border border-slate-200 bg-white hover:bg-slate-50 text-slate-700 text-sm font-medium transition-colors cursor-pointer whitespace-nowrap"
          >
            Close
          </button>
        </div>
      </div>
    </div>
  );
}
