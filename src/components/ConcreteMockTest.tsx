import { useEffect, useState } from "react";
import {
  ArrowLeft,
  ArrowRight,
  CheckCircle2,
  Clock,
  Layers,
  RotateCcw,
  Shuffle,
  Trophy,
  XCircle,
} from "lucide-react";
import {
  CONCRETE_TECHNOLOGY_QUESTIONS,
  ObjectiveQuestion,
  OptionKey,
  getShuffledMockTest,
} from "../data/concreteQuestions";

interface ConcreteMockTestProps {
  onBackHome: () => void;
  autoStartSignal?: number;
}

interface AttemptSummary {
  id: string;
  dateIso: string;
  score: number;
  total: number;
  seconds: number;
}

type ExamPhase = "hub" | "active" | "results";
type ReviewFilter = "wrong" | "all";

const STORAGE_KEY = "civil_obj_concrete_attempts_v1";
const OPTION_KEYS: OptionKey[] = ["A", "B", "C", "D"];

function formatDuration(totalSeconds: number): string {
  const mins = Math.floor(totalSeconds / 60);
  const secs = totalSeconds % 60;
  return `${String(mins).padStart(2, "0")}:${String(secs).padStart(2, "0")}`;
}

export function ConcreteMockTest({ onBackHome, autoStartSignal = 0 }: ConcreteMockTestProps) {
  const [phase, setPhase] = useState<ExamPhase>("hub");
  const [questions, setQuestions] = useState<ObjectiveQuestion[]>([]);
  const [currentIndex, setCurrentIndex] = useState(0);
  const [answers, setAnswers] = useState<Record<number, OptionKey>>({});
  const [elapsedSeconds, setElapsedSeconds] = useState(0);
  const [confirmUnanswered, setConfirmUnanswered] = useState(false);
  const [reviewFilter, setReviewFilter] = useState<ReviewFilter>("wrong");
  const [imageError, setImageError] = useState(false);
  const [recentAttempts, setRecentAttempts] = useState<AttemptSummary[]>(() => {
    try {
      const raw = localStorage.getItem(STORAGE_KEY);
      return raw ? (JSON.parse(raw) as AttemptSummary[]) : [];
    } catch {
      return [];
    }
  });

  const startNewMockTest = () => {
    const freshTen = getShuffledMockTest(10);
    setQuestions(freshTen);
    setCurrentIndex(0);
    setAnswers({});
    setElapsedSeconds(0);
    setConfirmUnanswered(false);
    setReviewFilter("wrong");
    setPhase("active");
    window.scrollTo({ top: 0, behavior: "smooth" });
  };

  useEffect(() => {
    if (autoStartSignal > 0) {
      startNewMockTest();
    }
  }, [autoStartSignal]);

  useEffect(() => {
    if (phase !== "active") return;
    const timer = window.setInterval(() => {
      setElapsedSeconds((prev) => prev + 1);
    }, 1000);
    return () => window.clearInterval(timer);
  }, [phase]);

  const handleSelectOption = (questionId: number, option: OptionKey) => {
    setAnswers((prev) => ({
      ...prev,
      [questionId]: option,
    }));
    setConfirmUnanswered(false);
  };

  const finalizeExam = () => {
    const score = questions.reduce((acc, q) => {
      return answers[q.id] === q.correctAnswer ? acc + 1 : acc;
    }, 0);

    const newAttempt: AttemptSummary = {
      id: `${Date.now()}`,
      dateIso: new Date().toISOString(),
      score,
      total: questions.length,
      seconds: elapsedSeconds,
    };

    const updated = [newAttempt, ...recentAttempts].slice(0, 6);
    setRecentAttempts(updated);
    try {
      localStorage.setItem(STORAGE_KEY, JSON.stringify(updated));
    } catch {
      // Ignore storage quota errors cleanly
    }

    setReviewFilter(score === questions.length ? "all" : "wrong");
    setPhase("results");
    setConfirmUnanswered(false);
    window.scrollTo({ top: 0, behavior: "smooth" });
  };

  const handleRequestSubmit = () => {
    const unansweredCount = questions.filter((q) => !answers[q.id]).length;
    if (unansweredCount > 0 && !confirmUnanswered) {
      setConfirmUnanswered(true);
      return;
    }
    finalizeExam();
  };

  // Hub View
  if (phase === "hub") {
    const topics = [
      { name: "Cement & Hydration", range: "Q1 – Q10", count: 10 },
      { name: "Aggregates & Water", range: "Q11 – Q20", count: 10 },
      { name: "Fresh Concrete & Workability", range: "Q21 – Q30", count: 10 },
      { name: "Hardened Concrete & Durability", range: "Q31 – Q50", count: 20 },
    ];

    const bestScore =
      recentAttempts.length > 0
        ? Math.max(...recentAttempts.map((a) => a.score))
        : null;

    return (
      <div className="space-y-8">
        <div className="flex items-center justify-between gap-4">
          <button
            type="button"
            onClick={onBackHome}
            className="min-h-[44px] px-3 -ml-3 inline-flex items-center gap-2 text-sm font-medium text-slate-600 hover:text-blue-700 transition-colors cursor-pointer rounded-xl focus-visible:outline-2 focus-visible:outline-blue-600"
          >
            <ArrowLeft className="w-4 h-4" />
            <span>Back to Home</span>
          </button>
        </div>

        {/* Concrete Technology Hero Card */}
        <div className="bg-white border border-slate-200 rounded-2xl overflow-hidden shadow-sm grid grid-cols-1 lg:grid-cols-12 items-stretch">
          <div className="lg:col-span-7 p-6 sm:p-8 flex flex-col justify-between">
            <div>
              <div className="text-xs font-medium text-blue-700 mb-2">
                Concrete Technology · 50 Question Bank
              </div>
              <h1 className="text-2xl sm:text-3xl font-bold text-slate-900 tracking-tight text-balance">
                Concrete Technology Objective Mock Test
              </h1>
              <p className="mt-3 text-sm sm:text-base text-slate-600 leading-relaxed max-w-2xl">
                Every mock exam randomly shuffles and selects 10 objective questions from the complete 50-question Concrete Technology bank. Review your obtained score immediately and study the correct answers for any missed questions.
              </p>

              <div className="mt-6 grid grid-cols-3 gap-4 pt-5 border-t border-slate-100">
                <div>
                  <div className="text-xs text-slate-500">Questions / Test</div>
                  <div className="text-xl font-bold text-slate-900 tabular-nums mt-0.5">10</div>
                </div>
                <div>
                  <div className="text-xs text-slate-500">Total Bank</div>
                  <div className="text-xl font-bold text-slate-900 tabular-nums mt-0.5">
                    {CONCRETE_TECHNOLOGY_QUESTIONS.length}
                  </div>
                </div>
                <div>
                  <div className="text-xs text-slate-500">Best Score</div>
                  <div className="text-xl font-bold text-blue-700 tabular-nums mt-0.5">
                    {bestScore !== null ? `${bestScore}/10` : "—"}
                  </div>
                </div>
              </div>
            </div>

            <div className="mt-7 flex flex-col sm:flex-row gap-3">
              <button
                type="button"
                onClick={startNewMockTest}
                className="min-h-[48px] px-6 py-3 rounded-xl bg-blue-700 hover:bg-blue-800 active:scale-[0.99] text-white text-sm font-semibold inline-flex items-center justify-center gap-2 transition-all cursor-pointer shadow-sm whitespace-nowrap focus-visible:outline-2 focus-visible:outline-blue-600"
              >
                <Shuffle className="w-4 h-4" />
                <span>Start 10-Question Mock Test</span>
              </button>
            </div>
          </div>

          <div className="lg:col-span-5 relative min-h-[220px] bg-blue-950">
            {!imageError ? (
              <img
                src="/src/assets/images/concrete_testing_lab_1796471278609.jpg"
                alt="Concrete cylinders, structural blueprints, and caliper in civil engineering testing laboratory"
                referrerPolicy="no-referrer"
                onError={() => setImageError(true)}
                className="w-full h-full object-cover lg:absolute lg:inset-0"
              />
            ) : (
              <div className="w-full h-full min-h-[220px] bg-gradient-to-br from-blue-900 to-slate-900 flex flex-col items-center justify-center p-6 text-white text-center">
                <Layers className="w-10 h-10 text-blue-300 mb-3" />
                <span className="text-sm font-medium text-blue-100">
                  Concrete Testing & Material Science
                </span>
              </div>
            )}
          </div>
        </div>

        {/* Topics Covered & Recent Attempts */}
        <div className="grid grid-cols-1 lg:grid-cols-12 gap-6">
          <div className="lg:col-span-7 bg-white border border-slate-200 rounded-2xl p-6">
            <h2 className="text-base sm:text-lg font-semibold text-slate-900">
              Syllabus Coverage (50 Questions)
            </h2>
            <p className="text-xs sm:text-sm text-slate-500 mt-1">
              Questions are shuffled across all four core Concrete Technology sections on every attempt.
            </p>
            <div className="mt-4 divide-y divide-slate-100">
              {topics.map((topic, i) => (
                <div key={topic.name} className="py-3.5 flex items-center justify-between gap-4">
                  <div className="flex items-center gap-3 min-w-0">
                    <span className="text-xs font-mono font-semibold text-blue-700 tabular-nums shrink-0">
                      0{i + 1}.
                    </span>
                    <span className="text-sm font-medium text-slate-800 truncate">
                      {topic.name}
                    </span>
                  </div>
                  <span className="text-xs text-slate-500 tabular-nums whitespace-nowrap shrink-0">
                    {topic.count} Questions
                  </span>
                </div>
              ))}
            </div>
          </div>

          <div className="lg:col-span-5 bg-white border border-slate-200 rounded-2xl p-6">
            <h2 className="text-base sm:text-lg font-semibold text-slate-900">
              Recent Mock Attempts
            </h2>
            <p className="text-xs sm:text-sm text-slate-500 mt-1">
              Track your accuracy across 10-question shuffled practice tests.
            </p>

            {recentAttempts.length === 0 ? (
              <div className="mt-6 py-8 text-center border border-dashed border-slate-200 rounded-xl px-4">
                <p className="text-sm text-slate-600">
                  No mock exams completed yet.
                </p>
                <p className="text-xs text-slate-500 mt-1">
                  Start your first 10-question test to record your score here.
                </p>
              </div>
            ) : (
              <div className="mt-4 divide-y divide-slate-100">
                {recentAttempts.map((attempt, idx) => {
                  const pct = Math.round((attempt.score / attempt.total) * 100);
                  return (
                    <div key={attempt.id} className="py-3 flex items-center justify-between gap-3">
                      <div>
                        <div className="text-sm font-medium text-slate-800 tabular-nums">
                          Attempt #{recentAttempts.length - idx}
                        </div>
                        <div className="text-xs text-slate-500 tabular-nums">
                          Time {formatDuration(attempt.seconds)}
                        </div>
                      </div>
                      <div className="text-right tabular-nums">
                        <div className="text-sm font-bold text-blue-700">
                          {attempt.score}/{attempt.total}
                        </div>
                        <div className="text-xs text-slate-500">{pct}%</div>
                      </div>
                    </div>
                  );
                })}
              </div>
            )}
          </div>
        </div>
      </div>
    );
  }

  // Active 10-Question Mock Test View
  if (phase === "active") {
    const activeQuestion = questions[currentIndex];
    const selectedOption = answers[activeQuestion.id];
    const answeredCount = questions.filter((q) => Boolean(answers[q.id])).length;
    const progressPercent = ((currentIndex + 1) / questions.length) * 100;
    const unansweredCount = questions.length - answeredCount;

    return (
      <div className="max-w-3xl mx-auto space-y-5 pb-24 sm:pb-8">
        {/* Top Exam Status Bar */}
        <div className="bg-white border border-slate-200 rounded-2xl p-4 sm:p-5">
          <div className="flex flex-wrap items-center justify-between gap-3">
            <button
              type="button"
              onClick={() => setPhase("hub")}
              className="min-h-[44px] px-2 -ml-2 inline-flex items-center gap-1.5 text-sm font-medium text-slate-600 hover:text-blue-700 cursor-pointer rounded-xl focus-visible:outline-2 focus-visible:outline-blue-600"
            >
              <ArrowLeft className="w-4 h-4" />
              <span>Exit Test</span>
            </button>

            <div className="flex items-center gap-4 text-xs sm:text-sm text-slate-600 tabular-nums">
              <span>
                Answered <strong className="text-slate-900">{answeredCount}</strong>/{questions.length}
              </span>
              <span aria-hidden="true" className="text-slate-300">·</span>
              <span className="inline-flex items-center gap-1.5 font-mono text-blue-700 font-medium">
                <Clock className="w-4 h-4" aria-hidden="true" />
                {formatDuration(elapsedSeconds)}
              </span>
            </div>
          </div>

          {/* Progress Bar */}
          <div className="mt-3">
            <div className="flex items-center justify-between text-xs text-slate-500 mb-1.5 tabular-nums">
              <span>Concrete Technology Mock Test</span>
              <span>
                Question {String(currentIndex + 1).padStart(2, "0")} of {questions.length}
              </span>
            </div>
            <div className="h-2 w-full bg-slate-100 rounded-full overflow-hidden">
              <div
                className="h-full bg-blue-600 transition-all duration-200"
                style={{ width: `${progressPercent}%` }}
              />
            </div>
          </div>

          {/* Quick Jump Question Numbers (1 - 10) */}
          <div className="mt-4 grid grid-cols-5 sm:grid-cols-10 gap-1.5">
            {questions.map((q, idx) => {
              const isCurrent = idx === currentIndex;
              const isAnswered = Boolean(answers[q.id]);
              return (
                <button
                  key={q.id}
                  type="button"
                  onClick={() => {
                    setCurrentIndex(idx);
                    setConfirmUnanswered(false);
                  }}
                  aria-label={`Go to question ${idx + 1}${isAnswered ? ", answered" : ""}`}
                  className={`min-h-[40px] rounded-lg text-xs font-mono font-semibold tabular-nums transition-colors cursor-pointer focus-visible:outline-2 focus-visible:outline-blue-600 ${
                    isCurrent
                      ? "bg-blue-700 text-white"
                      : isAnswered
                      ? "bg-blue-50 text-blue-700 border border-blue-200"
                      : "bg-slate-50 text-slate-600 border border-slate-200 hover:bg-slate-100"
                  }`}
                >
                  {idx + 1}
                </button>
              );
            })}
          </div>
        </div>

        {/* Question Card */}
        <div className="bg-white border border-slate-200 rounded-2xl p-5 sm:p-8 shadow-sm">
          <div className="text-xs font-medium text-blue-700 mb-2">
            {activeQuestion.topic} · Question {currentIndex + 1} of {questions.length}
          </div>
          <h2 className="text-lg sm:text-xl font-semibold text-slate-900 leading-snug">
            {activeQuestion.question}
          </h2>

          <div className="mt-6 space-y-3" role="radiogroup" aria-label="Answer options">
            {OPTION_KEYS.map((key) => {
              const isSelected = selectedOption === key;
              return (
                <button
                  key={key}
                  type="button"
                  role="radio"
                  aria-checked={isSelected}
                  onClick={() => handleSelectOption(activeQuestion.id, key)}
                  className={`w-full min-h-[54px] p-4 rounded-xl border text-left flex items-center gap-3.5 transition-colors cursor-pointer focus-visible:outline-2 focus-visible:outline-blue-600 ${
                    isSelected
                      ? "bg-blue-50 border-blue-600 text-slate-900"
                      : "bg-white border-slate-200 text-slate-800 hover:border-blue-300 hover:bg-slate-50/70"
                  }`}
                >
                  <span
                    className={`w-8 h-8 rounded-lg text-xs font-mono font-semibold flex items-center justify-center shrink-0 transition-colors ${
                      isSelected
                        ? "bg-blue-700 text-white"
                        : "bg-slate-100 text-slate-700"
                    }`}
                  >
                    {key}
                  </span>
                  <span className="text-sm sm:text-base font-medium leading-snug">
                    {activeQuestion.options[key]}
                  </span>
                </button>
              );
            })}
          </div>
        </div>

        {/* Unanswered Warning Banner (inline, no window.alert) */}
        {confirmUnanswered && (
          <div className="bg-amber-50 border border-amber-200 rounded-2xl p-4 flex flex-col sm:flex-row sm:items-center justify-between gap-3">
            <p className="text-sm text-amber-900 font-medium">
              You have {unansweredCount} unanswered {unansweredCount === 1 ? "question" : "questions"}. Submit now or review them?
            </p>
            <div className="flex items-center gap-2 shrink-0">
              <button
                type="button"
                onClick={() => {
                  const firstMissingIdx = questions.findIndex((q) => !answers[q.id]);
                  if (firstMissingIdx !== -1) setCurrentIndex(firstMissingIdx);
                  setConfirmUnanswered(false);
                }}
                className="min-h-[44px] px-3.5 py-2 rounded-xl border border-amber-300 bg-white text-xs font-semibold text-amber-900 hover:bg-amber-100 cursor-pointer whitespace-nowrap"
              >
                Go to Unanswered
              </button>
              <button
                type="button"
                onClick={finalizeExam}
                className="min-h-[44px] px-4 py-2 rounded-xl bg-blue-700 hover:bg-blue-800 text-xs font-semibold text-white cursor-pointer whitespace-nowrap"
              >
                Submit Anyway
              </button>
            </div>
          </div>
        )}

        {/* Thumb-Zone Bottom Controls */}
        <div className="fixed bottom-0 left-0 right-0 sm:static z-40 bg-white/95 sm:bg-transparent backdrop-blur-md sm:backdrop-blur-none border-t sm:border-t-0 border-slate-200 px-3 pt-3 pb-[calc(env(safe-area-inset-bottom)+0.75rem)] sm:p-0">
          <div className="max-w-3xl mx-auto flex items-center justify-between gap-3">
            <button
              type="button"
              disabled={currentIndex === 0}
              onClick={() => {
                setCurrentIndex((prev) => Math.max(0, prev - 1));
                setConfirmUnanswered(false);
              }}
              className="min-h-[48px] px-4 py-2.5 rounded-xl border border-slate-200 bg-white text-sm font-medium text-slate-700 hover:bg-slate-50 disabled:opacity-40 disabled:cursor-not-allowed inline-flex items-center gap-2 cursor-pointer whitespace-nowrap focus-visible:outline-2 focus-visible:outline-blue-600"
            >
              <ArrowLeft className="w-4 h-4" />
              <span>Previous</span>
            </button>

            {currentIndex < questions.length - 1 ? (
              <div className="flex items-center gap-2">
                {answeredCount === questions.length && (
                  <button
                    type="button"
                    onClick={handleRequestSubmit}
                    className="min-h-[48px] px-4 py-2.5 rounded-xl border border-blue-200 bg-blue-50 text-blue-700 hover:bg-blue-100 text-sm font-semibold cursor-pointer whitespace-nowrap"
                  >
                    Finish Exam
                  </button>
                )}
                <button
                  type="button"
                  onClick={() => {
                    setCurrentIndex((prev) => Math.min(questions.length - 1, prev + 1));
                    setConfirmUnanswered(false);
                  }}
                  className="min-h-[48px] px-5 py-2.5 rounded-xl bg-blue-700 hover:bg-blue-800 text-white text-sm font-semibold inline-flex items-center gap-2 cursor-pointer whitespace-nowrap focus-visible:outline-2 focus-visible:outline-blue-600"
                >
                  <span>Next</span>
                  <ArrowRight className="w-4 h-4" />
                </button>
              </div>
            ) : (
              <button
                type="button"
                onClick={handleRequestSubmit}
                className="min-h-[48px] px-6 py-2.5 rounded-xl bg-blue-700 hover:bg-blue-800 text-white text-sm font-semibold inline-flex items-center gap-2 cursor-pointer whitespace-nowrap shadow-sm focus-visible:outline-2 focus-visible:outline-blue-600"
              >
                <CheckCircle2 className="w-4 h-4" />
                <span>Submit Mock Test</span>
              </button>
            )}
          </div>
        </div>
      </div>
    );
  }

  // Results & Wrong-Answer Solutions View
  const evaluated = questions.map((q, idx) => {
    const chosen = answers[q.id];
    const isCorrect = chosen === q.correctAnswer;
    return {
      order: idx + 1,
      question: q,
      chosen,
      isCorrect,
    };
  });

  const correctCount = evaluated.filter((item) => item.isCorrect).length;
  const wrongItems = evaluated.filter((item) => !item.isCorrect);
  const unansweredCount = evaluated.filter((item) => !item.chosen).length;
  const wrongAttemptedCount = wrongItems.length - unansweredCount;
  const percentage = Math.round((correctCount / questions.length) * 100);

  const displayedReviewItems = reviewFilter === "wrong" ? wrongItems : evaluated;

  let performanceNote = "Keep practicing core fundamentals—review the wrong answers below and try another shuffled set.";
  if (percentage >= 90) {
    performanceNote = "Outstanding mastery of Concrete Technology fundamentals.";
  } else if (percentage >= 70) {
    performanceNote = "Strong performance! Review the missed questions below to sharpen your accuracy.";
  } else if (percentage >= 50) {
    performanceNote = "Good foundation. Studying the correct answers below will boost your next score.";
  }

  return (
    <div className="max-w-4xl mx-auto space-y-6 pb-8">
      {/* Score Summary Card */}
      <div className="bg-white border border-slate-200 rounded-2xl p-6 sm:p-8 shadow-sm">
        <div className="flex flex-col md:flex-row md:items-center justify-between gap-6">
          <div>
            <div className="inline-flex items-center gap-2 text-xs font-medium text-blue-700 mb-2">
              <Trophy className="w-4 h-4" aria-hidden="true" />
              <span>Concrete Technology Mock Test Result</span>
            </div>
            <h1 className="text-2xl sm:text-3xl font-bold text-slate-900 tabular-nums">
              You scored {correctCount} out of {questions.length} ({percentage}%)
            </h1>
            <p className="mt-2 text-sm sm:text-base text-slate-600 max-w-2xl">
              {performanceNote}
            </p>
          </div>

          <div className="flex flex-col sm:flex-row gap-3 shrink-0">
            <button
              type="button"
              onClick={startNewMockTest}
              className="min-h-[48px] px-5 py-3 rounded-xl bg-blue-700 hover:bg-blue-800 text-white text-sm font-semibold inline-flex items-center justify-center gap-2 transition-colors cursor-pointer whitespace-nowrap focus-visible:outline-2 focus-visible:outline-blue-600"
            >
              <RotateCcw className="w-4 h-4" />
              <span>New Shuffled Test (10 Qs)</span>
            </button>
            <button
              type="button"
              onClick={() => setPhase("hub")}
              className="min-h-[48px] px-4 py-3 rounded-xl border border-slate-200 bg-white hover:bg-slate-50 text-slate-700 text-sm font-medium transition-colors cursor-pointer whitespace-nowrap"
            >
              Subject Overview
            </button>
          </div>
        </div>

        {/* Metrics Strip */}
        <div className="mt-6 pt-6 border-t border-slate-100 grid grid-cols-2 sm:grid-cols-4 gap-4 tabular-nums">
          <div>
            <div className="text-xs text-slate-500">Correct Answers</div>
            <div className="mt-1 text-xl font-bold text-emerald-700 inline-flex items-center gap-1.5">
              <CheckCircle2 className="w-5 h-5" aria-hidden="true" />
              <span>{correctCount}</span>
            </div>
          </div>
          <div>
            <div className="text-xs text-slate-500">Wrong Answers</div>
            <div className="mt-1 text-xl font-bold text-rose-700 inline-flex items-center gap-1.5">
              <XCircle className="w-5 h-5" aria-hidden="true" />
              <span>{wrongAttemptedCount}</span>
            </div>
          </div>
          <div>
            <div className="text-xs text-slate-500">Unanswered</div>
            <div className="mt-1 text-xl font-bold text-slate-800">
              {unansweredCount}
            </div>
          </div>
          <div>
            <div className="text-xs text-slate-500">Time Taken</div>
            <div className="mt-1 text-xl font-bold font-mono text-blue-700">
              {formatDuration(elapsedSeconds)}
            </div>
          </div>
        </div>
      </div>

      {/* Wrong Answers & Correct Solutions Review */}
      <div className="bg-white border border-slate-200 rounded-2xl p-6 sm:p-8 shadow-sm">
        <div className="flex flex-col sm:flex-row sm:items-center justify-between gap-4 pb-5 border-b border-slate-100">
          <div>
            <h2 className="text-lg sm:text-xl font-semibold text-slate-900">
              Answer Review &amp; Corrections
            </h2>
            <p className="text-xs sm:text-sm text-slate-500 mt-0.5">
              {wrongItems.length > 0
                ? "Inspect every missed question alongside its verified correct answer."
                : "Perfect score! All 10 questions were answered correctly."}
            </p>
          </div>

          {/* Segmented Filter Control */}
          <div className="inline-flex items-center gap-1 p-1 bg-slate-100 rounded-xl self-start sm:self-auto">
            <button
              type="button"
              onClick={() => setReviewFilter("wrong")}
              className={`min-h-[40px] px-3.5 py-1.5 text-xs font-semibold rounded-lg transition-colors cursor-pointer whitespace-nowrap ${
                reviewFilter === "wrong"
                  ? "bg-white text-blue-700 shadow-sm"
                  : "text-slate-600 hover:text-slate-900"
              }`}
            >
              Wrong Answers ({wrongItems.length})
            </button>
            <button
              type="button"
              onClick={() => setReviewFilter("all")}
              className={`min-h-[40px] px-3.5 py-1.5 text-xs font-semibold rounded-lg transition-colors cursor-pointer whitespace-nowrap ${
                reviewFilter === "all"
                  ? "bg-white text-blue-700 shadow-sm"
                  : "text-slate-600 hover:text-slate-900"
              }`}
            >
              All 10 Questions
            </button>
          </div>
        </div>

        {displayedReviewItems.length === 0 ? (
          <div className="py-10 text-center">
            <CheckCircle2 className="w-10 h-10 text-emerald-600 mx-auto mb-3" />
            <p className="text-base font-semibold text-slate-900">
              Zero wrong answers in this 10-question test!
            </p>
            <p className="text-sm text-slate-500 mt-1">
              Switch to &ldquo;All 10 Questions&rdquo; to review all questions, or start a new shuffled test.
            </p>
          </div>
        ) : (
          <div className="divide-y divide-slate-100">
            {displayedReviewItems.map(({ order, question, chosen, isCorrect }) => (
              <div key={question.id} className="py-6 first:pt-5 last:pb-2">
                <div className="flex flex-wrap items-center justify-between gap-2 mb-2">
                  <span className="text-xs text-slate-500 tabular-nums">
                    Test Q{order} · Bank #{question.id} · {question.topic}
                  </span>

                  {isCorrect ? (
                    <span className="inline-flex items-center gap-1.5 text-xs font-semibold text-emerald-700">
                      <CheckCircle2 className="w-4 h-4" aria-hidden="true" />
                      <span>Correct</span>
                    </span>
                  ) : chosen ? (
                    <span className="inline-flex items-center gap-1.5 text-xs font-semibold text-rose-700">
                      <XCircle className="w-4 h-4" aria-hidden="true" />
                      <span>Wrong Answer</span>
                    </span>
                  ) : (
                    <span className="inline-flex items-center gap-1.5 text-xs font-semibold text-amber-700">
                      <XCircle className="w-4 h-4" aria-hidden="true" />
                      <span>Unanswered</span>
                    </span>
                  )}
                </div>

                <h3 className="text-base font-semibold text-slate-900 leading-snug">
                  {question.question}
                </h3>

                <div className="mt-4 grid grid-cols-1 sm:grid-cols-2 gap-3 text-sm">
                  {!isCorrect && (
                    <div className="p-3.5 rounded-xl bg-rose-50/70 border border-rose-200">
                      <div className="text-xs font-medium text-rose-700 mb-1">
                        Your Answer
                      </div>
                      <div className="font-medium text-slate-900">
                        {chosen
                          ? `${chosen}. ${question.options[chosen]}`
                          : "No option selected"}
                      </div>
                    </div>
                  )}

                  <div
                    className={`p-3.5 rounded-xl bg-emerald-50/70 border border-emerald-200 ${
                      isCorrect ? "sm:col-span-2" : ""
                    }`}
                  >
                    <div className="text-xs font-medium text-emerald-800 mb-1">
                      Correct Answer
                    </div>
                    <div className="font-semibold text-slate-900">
                      {question.correctAnswer}. {question.options[question.correctAnswer]}
                    </div>
                  </div>
                </div>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  );
}
