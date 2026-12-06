import { useState } from "react";
import { ChevronLeft, ChevronRight, Quote, Shuffle } from "lucide-react";
import { CIVIL_QUOTES } from "../data/quotes";

interface QuoteShowcaseProps {
  compact?: boolean;
  onViewAllQuotes?: () => void;
}

export function QuoteShowcase({ compact = false, onViewAllQuotes }: QuoteShowcaseProps) {
  const [activeIndex, setActiveIndex] = useState(0);
  const currentQuote = CIVIL_QUOTES[activeIndex];

  const handlePrev = () => {
    setActiveIndex((prev) => (prev === 0 ? CIVIL_QUOTES.length - 1 : prev - 1));
  };

  const handleNext = () => {
    setActiveIndex((prev) => (prev === CIVIL_QUOTES.length - 1 ? 0 : prev + 1));
  };

  const handleRandom = () => {
    if (CIVIL_QUOTES.length <= 1) return;
    let next = Math.floor(Math.random() * CIVIL_QUOTES.length);
    if (next === activeIndex) {
      next = (activeIndex + 1) % CIVIL_QUOTES.length;
    }
    setActiveIndex(next);
  };

  return (
    <section aria-label="Civil Engineering Inspirational Quotes" className="w-full">
      <div className="bg-white border border-slate-200 rounded-2xl p-6 sm:p-8 shadow-sm">
        <div className="flex flex-wrap items-center justify-between gap-4 pb-5 border-b border-slate-100">
          <div className="flex items-center gap-3">
            <div className="w-10 h-10 rounded-xl bg-blue-50 text-blue-700 flex items-center justify-center shrink-0">
              <Quote className="w-5 h-5" aria-hidden="true" />
            </div>
            <div>
              <h2 className="text-lg sm:text-xl font-semibold text-slate-900">
                Engineering Inspiration
              </h2>
              <p className="text-xs sm:text-sm text-slate-500 tabular-nums">
                Quote {String(activeIndex + 1).padStart(2, "0")} of {CIVIL_QUOTES.length}
              </p>
            </div>
          </div>

          <div className="flex items-center gap-2">
            <button
              type="button"
              onClick={handlePrev}
              aria-label="Previous quote"
              className="min-h-[44px] min-w-[44px] flex items-center justify-center rounded-xl border border-slate-200 bg-white text-slate-700 hover:bg-blue-50 hover:text-blue-700 hover:border-blue-200 transition-colors cursor-pointer focus-visible:outline-2 focus-visible:outline-blue-600"
            >
              <ChevronLeft className="w-5 h-5" />
            </button>
            <button
              type="button"
              onClick={handleRandom}
              aria-label="Random quote"
              className="min-h-[44px] px-3.5 flex items-center justify-center gap-2 rounded-xl border border-slate-200 bg-white text-xs sm:text-sm font-medium text-slate-700 hover:bg-blue-50 hover:text-blue-700 hover:border-blue-200 transition-colors cursor-pointer whitespace-nowrap shrink-0 focus-visible:outline-2 focus-visible:outline-blue-600"
            >
              <Shuffle className="w-4 h-4" />
              <span>Inspire Me</span>
            </button>
            <button
              type="button"
              onClick={handleNext}
              aria-label="Next quote"
              className="min-h-[44px] min-w-[44px] flex items-center justify-center rounded-xl border border-slate-200 bg-white text-slate-700 hover:bg-blue-50 hover:text-blue-700 hover:border-blue-200 transition-colors cursor-pointer focus-visible:outline-2 focus-visible:outline-blue-600"
            >
              <ChevronRight className="w-5 h-5" />
            </button>
          </div>
        </div>

        <blockquote className="pt-6 pb-4">
          <p className="text-lg sm:text-2xl font-medium leading-relaxed text-slate-900">
            “{currentQuote.text}”
          </p>
          <footer className="mt-5 flex flex-wrap items-center justify-between gap-3">
            <div className="text-sm text-slate-600">
              <span className="font-semibold text-blue-700">{currentQuote.author}</span>
              <span className="mx-2 text-slate-300" aria-hidden="true">·</span>
              <span>{currentQuote.role}</span>
            </div>

            {compact && onViewAllQuotes && (
              <button
                type="button"
                onClick={onViewAllQuotes}
                className="min-h-[44px] px-4 py-2 text-sm font-medium text-blue-700 hover:text-blue-800 hover:bg-blue-50 rounded-xl transition-colors cursor-pointer whitespace-nowrap shrink-0 focus-visible:outline-2 focus-visible:outline-blue-600"
              >
                Read All 15 Quotes
              </button>
            )}
          </footer>
        </blockquote>
      </div>

      {!compact && (
        <div className="mt-8 grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
          {CIVIL_QUOTES.map((quote, idx) => {
            const isSelected = idx === activeIndex;
            return (
              <button
                key={quote.id}
                type="button"
                onClick={() => setActiveIndex(idx)}
                className={`text-left p-5 rounded-2xl border transition-colors cursor-pointer flex flex-col justify-between min-h-[140px] focus-visible:outline-2 focus-visible:outline-blue-600 ${
                  isSelected
                    ? "bg-blue-50/70 border-blue-400"
                    : "bg-white border-slate-200 hover:border-blue-300"
                }`}
              >
                <div>
                  <div className="text-xs font-mono font-semibold text-blue-700 tabular-nums mb-2">
                    {String(quote.id).padStart(2, "0")}.
                  </div>
                  <p className="text-sm leading-relaxed text-slate-800">
                    “{quote.text}”
                  </p>
                </div>
                <div className="mt-4 pt-3 border-t border-slate-100 text-xs text-slate-500">
                  <span className="font-semibold text-slate-900">{quote.author}</span>
                  <span className="mx-1.5" aria-hidden="true">·</span>
                  <span>{quote.role}</span>
                </div>
              </button>
            );
          })}
        </div>
      )}
    </section>
  );
}
