import { useState } from "react";
import {
  ArrowRight,
  BookOpen,
  CheckCircle2,
  ClipboardCheck,
  Home,
  Layers,
  Quote,
  Shuffle,
} from "lucide-react";
import { ConcreteMockTest } from "./components/ConcreteMockTest";
import { OfflineIndicator } from "./components/OfflineIndicator";
import { PWAInstallButton } from "./components/PWAInstallButton";
import { QuoteShowcase } from "./components/QuoteShowcase";
import { SubjectIcon } from "./components/SubjectIcons";
import { SubjectModal } from "./components/SubjectModal";
import { CIVIL_QUOTES } from "./data/quotes";
import { CONCRETE_TECHNOLOGY_QUESTIONS } from "./data/concreteQuestions";
import { CIVIL_SUBJECTS, CivilSubject } from "./data/subjects";

type ActiveTab = "home" | "subjects" | "concrete" | "quotes";

export default function App() {
  const [activeTab, setActiveTab] = useState<ActiveTab>("home");
  const [autoStartSignal, setAutoStartSignal] = useState(0);
  const [selectedUpcomingSubject, setSelectedUpcomingSubject] = useState<CivilSubject | null>(null);
  const [heroImageError, setHeroImageError] = useState(false);
  const [labImageError, setLabImageError] = useState(false);

  const navigateToTab = (tab: ActiveTab) => {
    setActiveTab(tab);
    window.scrollTo({ top: 0, behavior: "smooth" });
  };

  const launchConcreteMockTest = () => {
    setActiveTab("concrete");
    setAutoStartSignal((prev) => prev + 1);
  };

  const handleSubjectClick = (subject: CivilSubject) => {
    if (subject.isAvailable) {
      navigateToTab("concrete");
    } else {
      setSelectedUpcomingSubject(subject);
    }
  };

  return (
    <div className="min-h-screen flex flex-col bg-slate-50 text-slate-900">
      {/* Desktop Top Bar (3-zone contract) + Compact Mobile Header */}
      <header className="sticky top-0 z-30 bg-white/95 backdrop-blur-md border-b border-slate-200">
        <div className="max-w-6xl mx-auto px-4 sm:px-6 h-14 sm:h-16 flex items-center justify-between gap-8">
          {/* Zone 1: Single-element Brand Wordmark */}
          <button
            type="button"
            onClick={() => navigateToTab("home")}
            className="text-base sm:text-lg font-display font-bold tracking-tight text-blue-800 whitespace-nowrap shrink-0 cursor-pointer focus-visible:outline-2 focus-visible:outline-blue-600"
          >
            Objectives in Civil Engineering
          </button>

          {/* Zone 2: Concise Single-Line Desktop Nav Links */}
          <nav
            aria-label="Primary navigation"
            className="hidden md:flex items-center gap-7 text-sm font-medium text-slate-600"
          >
            <button
              type="button"
              onClick={() => navigateToTab("home")}
              className={`py-1 whitespace-nowrap shrink-0 cursor-pointer transition-colors hover:text-blue-700 ${
                activeTab === "home" ? "text-blue-700 font-semibold underline underline-offset-8 decoration-2" : ""
              }`}
            >
              Homepage
            </button>
            <button
              type="button"
              onClick={() => navigateToTab("subjects")}
              className={`py-1 whitespace-nowrap shrink-0 cursor-pointer transition-colors hover:text-blue-700 ${
                activeTab === "subjects" ? "text-blue-700 font-semibold underline underline-offset-8 decoration-2" : ""
              }`}
            >
              Subjects
            </button>
            <button
              type="button"
              onClick={() => navigateToTab("concrete")}
              className={`py-1 whitespace-nowrap shrink-0 cursor-pointer transition-colors hover:text-blue-700 ${
                activeTab === "concrete" ? "text-blue-700 font-semibold underline underline-offset-8 decoration-2" : ""
              }`}
            >
              Mock Test
            </button>
            <button
              type="button"
              onClick={() => navigateToTab("quotes")}
              className={`py-1 whitespace-nowrap shrink-0 cursor-pointer transition-colors hover:text-blue-700 ${
                activeTab === "quotes" ? "text-blue-700 font-semibold underline underline-offset-8 decoration-2" : ""
              }`}
            >
              15 Quotes
            </button>
          </nav>

          {/* Zone 3: Single Primary Action */}
          <div className="flex items-center shrink-0">
            <button
              type="button"
              onClick={launchConcreteMockTest}
              className="min-h-[40px] px-3.5 sm:px-4 py-2 rounded-xl bg-blue-700 hover:bg-blue-800 text-white text-xs sm:text-sm font-semibold transition-colors whitespace-nowrap shrink-0 cursor-pointer focus-visible:outline-2 focus-visible:outline-blue-600"
            >
              Start Concrete Test
            </button>
          </div>
        </div>
      </header>

      {/* Main Content */}
      <main className="flex-1 max-w-6xl w-full mx-auto px-4 sm:px-6 pt-6 sm:pt-8 pb-24 md:pb-14">
        {activeTab === "home" && (
          <div className="space-y-10 sm:space-y-12">
            {/* Hero Section */}
            <section className="relative rounded-3xl overflow-hidden bg-blue-950 text-white shadow-sm">
              {!heroImageError && (
                <img
                  src="/src/assets/images/hero_civil_bridge_1796471277696.jpg"
                  alt="Modern concrete cable-stayed civil engineering bridge under clear blue sky"
                  referrerPolicy="no-referrer"
                  onError={() => setHeroImageError(true)}
                  className="absolute inset-0 w-full h-full object-cover"
                />
              )}
              <div
                className="absolute inset-0 bg-gradient-to-t from-slate-950/90 via-blue-950/65 to-blue-950/40"
                aria-hidden="true"
              />

              <div className="relative z-10 p-6 sm:p-10 lg:p-12 max-w-3xl">
                <p className="text-xs sm:text-sm font-medium text-blue-200 tracking-normal">
                  Objectives in Civil Engineering App · App Developed by Thaman Bahadur Khadka
                </p>
                <h1 className="mt-3 text-3xl sm:text-4xl lg:text-5xl font-bold tracking-tight text-white text-balance leading-[1.12]">
                  Inspiring Civil Engineers to Master Objective Fundamentals
                </h1>
                <p className="mt-4 text-sm sm:text-base text-blue-100 leading-relaxed max-w-2xl">
                  Practice shuffled 10-question mock tests across Civil Engineering subjects, measure your exam readiness, and review every missed answer with verified solutions.
                </p>

                <div className="mt-7 flex flex-col sm:flex-row gap-3">
                  <button
                    type="button"
                    onClick={launchConcreteMockTest}
                    className="min-h-[48px] px-6 py-3 rounded-xl bg-blue-600 hover:bg-blue-500 text-white text-sm font-semibold inline-flex items-center justify-center gap-2 transition-colors cursor-pointer whitespace-nowrap shadow-sm focus-visible:outline-2 focus-visible:outline-white"
                  >
                    <Shuffle className="w-4 h-4" />
                    <span>Start Concrete Mock Test (10 Qs)</span>
                  </button>
                  <button
                    type="button"
                    onClick={() => navigateToTab("subjects")}
                    className="min-h-[48px] px-5 py-3 rounded-xl bg-white/15 hover:bg-white/25 backdrop-blur-sm text-white text-sm font-semibold inline-flex items-center justify-center gap-2 transition-colors cursor-pointer whitespace-nowrap focus-visible:outline-2 focus-visible:outline-white"
                  >
                    <span>Explore Subjects</span>
                    <ArrowRight className="w-4 h-4" />
                  </button>
                  <PWAInstallButton variant="hero" />
                </div>
              </div>
            </section>

            {/* Full-Width Key Stats Strip */}
            <section aria-label="App highlights" className="grid grid-cols-2 lg:grid-cols-4 gap-4">
              <div className="bg-white border border-slate-200 rounded-2xl p-5">
                <div className="text-xs text-slate-500">Concrete Question Bank</div>
                <div className="mt-1 text-2xl font-bold text-blue-700 tabular-nums">
                  {CONCRETE_TECHNOLOGY_QUESTIONS.length} MCQs
                </div>
              </div>
              <div className="bg-white border border-slate-200 rounded-2xl p-5">
                <div className="text-xs text-slate-500">Questions Per Mock Test</div>
                <div className="mt-1 text-2xl font-bold text-slate-900 tabular-nums">
                  10 Shuffled
                </div>
              </div>
              <div className="bg-white border border-slate-200 rounded-2xl p-5">
                <div className="text-xs text-slate-500">Inspirational Quotes</div>
                <div className="mt-1 text-2xl font-bold text-slate-900 tabular-nums">
                  {CIVIL_QUOTES.length} Curated
                </div>
              </div>
              <div className="bg-white border border-slate-200 rounded-2xl p-5">
                <div className="text-xs text-slate-500">Engineering Subjects</div>
                <div className="mt-1 text-2xl font-bold text-slate-900 tabular-nums">
                  {CIVIL_SUBJECTS.length} Modules
                </div>
              </div>
            </section>

            {/* Featured Concrete Technology Segment */}
            <section aria-label="Featured subject Concrete Technology">
              <div className="flex items-end justify-between gap-4 mb-5">
                <div>
                  <h2 className="text-xl sm:text-2xl font-bold text-slate-900">
                    Active Practice Segment
                  </h2>
                  <p className="text-sm text-slate-600 mt-1">
                    Enter Concrete Technology to take a fresh shuffled 10-question mock exam.
                  </p>
                </div>
              </div>

              <div className="bg-white border border-slate-200 rounded-2xl overflow-hidden shadow-sm grid grid-cols-1 lg:grid-cols-12 items-stretch">
                <div className="lg:col-span-5 relative min-h-[210px] bg-blue-950">
                  {!labImageError ? (
                    <img
                      src="/src/assets/images/concrete_testing_lab_1796471278609.jpg"
                      alt="Concrete testing specimens and architectural blueprints"
                      referrerPolicy="no-referrer"
                      onError={() => setLabImageError(true)}
                      className="w-full h-full object-cover lg:absolute lg:inset-0"
                    />
                  ) : (
                    <div className="w-full h-full min-h-[210px] bg-gradient-to-br from-blue-800 to-blue-950 flex items-center justify-center text-white">
                      <Layers className="w-10 h-10 text-blue-200" />
                    </div>
                  )}
                </div>

                <div className="lg:col-span-7 p-6 sm:p-8 flex flex-col justify-between">
                  <div>
                    <div className="text-xs font-medium text-blue-700 mb-1.5">
                      Ready to Practice · 50 Questions · 10-Question Shuffled Mock Exam
                    </div>
                    <h3 className="text-xl sm:text-2xl font-bold text-slate-900">
                      Concrete Technology
                    </h3>
                    <p className="mt-2.5 text-sm sm:text-base text-slate-600 leading-relaxed">
                      Covers OPC properties, Bogue compounds, aggregate tests, slump and Vee-Bee workability, cube compressive strength, curing, and concrete durability. After each 10-question exam, view your obtained score and check the exact correct answer for every wrong response.
                    </p>
                  </div>

                  <div className="mt-6 pt-5 border-t border-slate-100 flex flex-wrap items-center gap-3">
                    <button
                      type="button"
                      onClick={launchConcreteMockTest}
                      className="min-h-[48px] px-5 py-2.5 rounded-xl bg-blue-700 hover:bg-blue-800 text-white text-sm font-semibold inline-flex items-center gap-2 transition-colors cursor-pointer whitespace-nowrap focus-visible:outline-2 focus-visible:outline-blue-600"
                    >
                      <ClipboardCheck className="w-4 h-4" />
                      <span>Take 10-Question Mock Test</span>
                    </button>
                    <button
                      type="button"
                      onClick={() => navigateToTab("concrete")}
                      className="min-h-[48px] px-4 py-2.5 rounded-xl border border-slate-200 bg-white hover:bg-blue-50 hover:text-blue-700 text-slate-700 text-sm font-medium transition-colors cursor-pointer whitespace-nowrap"
                    >
                      Open Subject Hub
                    </button>
                  </div>
                </div>
              </div>
            </section>

            {/* Engineering Subjects Overview */}
            <section aria-label="Civil Engineering Subjects">
              <div className="flex flex-wrap items-end justify-between gap-4 mb-5">
                <div>
                  <h2 className="text-xl sm:text-2xl font-bold text-slate-900">
                    Civil Engineering Subjects
                  </h2>
                  <p className="text-sm text-slate-600 mt-1">
                    Concrete Technology is active now; additional core disciplines are structured for upcoming banks.
                  </p>
                </div>
                <button
                  type="button"
                  onClick={() => navigateToTab("subjects")}
                  className="min-h-[44px] px-3 text-sm font-semibold text-blue-700 hover:text-blue-800 inline-flex items-center gap-1.5 cursor-pointer whitespace-nowrap"
                >
                  <span>View All Subjects</span>
                  <ArrowRight className="w-4 h-4" />
                </button>
              </div>

              <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
                {CIVIL_SUBJECTS.map((subject) => (
                  <button
                    key={subject.id}
                    type="button"
                    onClick={() => handleSubjectClick(subject)}
                    className={`text-left p-5 rounded-2xl border transition-all cursor-pointer flex flex-col justify-between min-h-[176px] focus-visible:outline-2 focus-visible:outline-blue-600 ${
                      subject.isAvailable
                        ? "bg-blue-50/50 border-blue-300 hover:border-blue-500 shadow-sm"
                        : "bg-white border-slate-200 hover:border-blue-300"
                    }`}
                  >
                    <div>
                      <div className="flex items-center justify-between gap-3 mb-3">
                        <div
                          className={`w-10 h-10 rounded-xl flex items-center justify-center shrink-0 ${
                            subject.isAvailable
                              ? "bg-blue-700 text-white"
                              : "bg-slate-100 text-slate-600"
                          }`}
                        >
                          <SubjectIcon subjectId={subject.id} className="w-5 h-5" />
                        </div>
                        <span
                          className={`text-xs font-medium tabular-nums ${
                            subject.isAvailable ? "text-blue-700" : "text-slate-500"
                          }`}
                        >
                          {subject.isAvailable
                            ? `${subject.totalQuestions} Questions · Active`
                            : "Coming Soon"}
                        </span>
                      </div>

                      <h3 className="text-base font-semibold text-slate-900">
                        {subject.title}
                      </h3>
                      <p className="mt-1.5 text-sm text-slate-600 leading-relaxed line-clamp-2">
                        {subject.description}
                      </p>
                    </div>

                    <div className="mt-4 pt-3 border-t border-slate-100 flex items-center justify-between text-xs font-semibold">
                      <span className={subject.isAvailable ? "text-blue-700" : "text-slate-600"}>
                        {subject.isAvailable ? "Enter Mock Test" : "View Syllabus Plan"}
                      </span>
                      <ArrowRight
                        className={`w-4 h-4 ${
                          subject.isAvailable ? "text-blue-700" : "text-slate-400"
                        }`}
                      />
                    </div>
                  </button>
                ))}
              </div>
            </section>

            {/* 15 Quotes Showcase on Homepage */}
            <QuoteShowcase
              compact
              onViewAllQuotes={() => navigateToTab("quotes")}
            />

            {/* Mobile App Install Banner */}
            <PWAInstallButton variant="card" />
          </div>
        )}

        {activeTab === "subjects" && (
          <div className="space-y-6">
            <div className="border-b border-slate-200 pb-5">
              <h1 className="text-2xl sm:text-3xl font-bold text-slate-900">
                Civil Engineering Objective Segments
              </h1>
              <p className="mt-2 text-sm sm:text-base text-slate-600 max-w-2xl">
                Select a discipline below. Concrete Technology includes 50 verified objective questions with randomized 10-question mock tests.
              </p>
            </div>

            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-5">
              {CIVIL_SUBJECTS.map((subject) => (
                <div
                  key={subject.id}
                  className={`rounded-2xl border p-6 flex flex-col justify-between ${
                    subject.isAvailable
                      ? "bg-white border-blue-300 shadow-sm"
                      : "bg-white border-slate-200"
                  }`}
                >
                  <div>
                    <div className="flex items-center justify-between gap-3 mb-4">
                      <div
                        className={`w-11 h-11 rounded-xl flex items-center justify-center ${
                          subject.isAvailable
                            ? "bg-blue-700 text-white"
                            : "bg-blue-50 text-blue-700"
                        }`}
                      >
                        <SubjectIcon subjectId={subject.id} className="w-5 h-5" />
                      </div>
                      <span
                        className={`text-xs font-semibold ${
                          subject.isAvailable ? "text-emerald-700" : "text-slate-500"
                        }`}
                      >
                        {subject.isAvailable ? (
                          <span className="inline-flex items-center gap-1">
                            <CheckCircle2 className="w-3.5 h-3.5" aria-hidden="true" />
                            <span>50 Questions Ready</span>
                          </span>
                        ) : (
                          "Question Bank Upcoming"
                        )}
                      </span>
                    </div>

                    <h2 className="text-lg font-bold text-slate-900">
                      {subject.title}
                    </h2>
                    <p className="mt-2 text-sm text-slate-600 leading-relaxed">
                      {subject.description}
                    </p>
                    <p className="mt-3 text-xs text-slate-500">
                      Topics: {subject.topics.join(" · ")}
                    </p>
                  </div>

                  <div className="mt-6 pt-4 border-t border-slate-100">
                    {subject.isAvailable ? (
                      <button
                        type="button"
                        onClick={() => navigateToTab("concrete")}
                        className="w-full min-h-[46px] px-4 py-2.5 rounded-xl bg-blue-700 hover:bg-blue-800 text-white text-sm font-semibold inline-flex items-center justify-center gap-2 transition-colors cursor-pointer whitespace-nowrap"
                      >
                        <span>Open Concrete Technology</span>
                        <ArrowRight className="w-4 h-4" />
                      </button>
                    ) : (
                      <button
                        type="button"
                        onClick={() => setSelectedUpcomingSubject(subject)}
                        className="w-full min-h-[46px] px-4 py-2.5 rounded-xl border border-slate-200 bg-slate-50 hover:bg-blue-50 hover:text-blue-700 hover:border-blue-200 text-slate-700 text-sm font-medium transition-colors cursor-pointer whitespace-nowrap"
                      >
                        View Module Details
                      </button>
                    )}
                  </div>
                </div>
              ))}
            </div>
          </div>
        )}

        {activeTab === "concrete" && (
          <ConcreteMockTest
            onBackHome={() => navigateToTab("home")}
            autoStartSignal={autoStartSignal}
          />
        )}

        {activeTab === "quotes" && (
          <div className="space-y-6">
            <div className="border-b border-slate-200 pb-5">
              <h1 className="text-2xl sm:text-3xl font-bold text-slate-900">
                15 Civil Engineering Quotes
              </h1>
              <p className="mt-2 text-sm sm:text-base text-slate-600 max-w-2xl">
                Curated thoughts from structural pioneers, concrete researchers, and civil builders to inspire disciplined daily practice.
              </p>
            </div>

            <QuoteShowcase compact={false} />
          </div>
        )}
      </main>

      {/* Clean Footer with Developer Credit */}
      <footer className="border-t border-slate-200 bg-white pb-20 md:pb-8">
        <div className="max-w-6xl mx-auto px-4 sm:px-6 py-6 flex flex-col sm:flex-row items-center justify-between gap-3 text-xs sm:text-sm text-slate-600">
          <div className="font-medium text-slate-800">
            Objectives in Civil Engineering App
          </div>
          <div>
            App Developed by: <strong className="text-blue-800 font-semibold">Thaman Bahadur Khadka</strong>
          </div>
        </div>
      </footer>

      {/* Mobile Fixed Bottom Tab Bar (Thumb Zone) */}
      <nav
        aria-label="Mobile bottom navigation"
        className="md:hidden fixed bottom-0 left-0 right-0 z-30 bg-white/95 backdrop-blur-md border-t border-slate-200 pb-[env(safe-area-inset-bottom)]"
      >
        <div className="grid grid-cols-4 h-14">
          <button
            type="button"
            onClick={() => navigateToTab("home")}
            className={`flex flex-col items-center justify-center gap-0.5 cursor-pointer transition-colors ${
              activeTab === "home" ? "text-blue-700" : "text-slate-500 hover:text-slate-800"
            }`}
          >
            <Home className="w-5 h-5" />
            <span className="text-[11px] font-medium tracking-tight">Home</span>
          </button>

          <button
            type="button"
            onClick={() => navigateToTab("subjects")}
            className={`flex flex-col items-center justify-center gap-0.5 cursor-pointer transition-colors ${
              activeTab === "subjects" ? "text-blue-700" : "text-slate-500 hover:text-slate-800"
            }`}
          >
            <BookOpen className="w-5 h-5" />
            <span className="text-[11px] font-medium tracking-tight">Subjects</span>
          </button>

          <button
            type="button"
            onClick={() => navigateToTab("concrete")}
            className={`flex flex-col items-center justify-center gap-0.5 cursor-pointer transition-colors ${
              activeTab === "concrete" ? "text-blue-700" : "text-slate-500 hover:text-slate-800"
            }`}
          >
            <ClipboardCheck className="w-5 h-5" />
            <span className="text-[11px] font-medium tracking-tight">Mock Test</span>
          </button>

          <button
            type="button"
            onClick={() => navigateToTab("quotes")}
            className={`flex flex-col items-center justify-center gap-0.5 cursor-pointer transition-colors ${
              activeTab === "quotes" ? "text-blue-700" : "text-slate-500 hover:text-slate-800"
            }`}
          >
            <Quote className="w-5 h-5" />
            <span className="text-[11px] font-medium tracking-tight">Quotes</span>
          </button>
        </div>
      </nav>

      {/* Offline Status Toast */}
      <OfflineIndicator />

      {/* Upcoming Subject Modal */}
      <SubjectModal
        subject={selectedUpcomingSubject}
        onClose={() => setSelectedUpcomingSubject(null)}
        onStartConcrete={launchConcreteMockTest}
      />
    </div>
  );
}
