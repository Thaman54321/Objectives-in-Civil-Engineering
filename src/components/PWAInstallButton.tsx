import { useState } from "react";
import { Download, Share, Smartphone, X } from "lucide-react";
import { usePWAInstall } from "../hooks/usePWAInstall";

interface PWAInstallButtonProps {
  variant?: "hero" | "card";
}

export function PWAInstallButton({ variant = "card" }: PWAInstallButtonProps) {
  const { isInstallable, isInstalled, isIOS, isMobileBrowser, install } =
    usePWAInstall();
  const [showGuide, setShowGuide] = useState(false);

  if (isInstalled) {
    return null;
  }

  const handleAction = async () => {
    if (isInstallable) {
      await install();
      return;
    }
    setShowGuide(true);
  };

  if (variant === "hero") {
    return (
      <>
        <button
          type="button"
          onClick={handleAction}
          className="min-h-[48px] px-5 py-3 rounded-xl bg-white/15 hover:bg-white/25 backdrop-blur-sm text-white text-sm font-semibold inline-flex items-center justify-center gap-2 transition-colors cursor-pointer whitespace-nowrap focus-visible:outline-2 focus-visible:outline-white"
        >
          {isInstallable ? (
            <>
              <Download className="w-4 h-4" />
              <span>Install Mobile App</span>
            </>
          ) : (
            <>
              <Smartphone className="w-4 h-4" />
              <span>{isIOS ? "Install on iPhone / iPad" : "Use on Mobile"}</span>
            </>
          )}
        </button>

        {showGuide && (
          <InstallGuideModal
            isIOS={isIOS}
            isMobileBrowser={isMobileBrowser}
            onClose={() => setShowGuide(false)}
          />
        )}
      </>
    );
  }

  return (
    <>
      <div className="bg-blue-50/70 border border-blue-200 rounded-2xl p-5 sm:p-6 flex flex-col sm:flex-row sm:items-center justify-between gap-4">
        <div className="flex items-start sm:items-center gap-3.5">
          <div className="w-11 h-11 rounded-xl bg-blue-700 text-white flex items-center justify-center shrink-0">
            <Smartphone className="w-5 h-5" aria-hidden="true" />
          </div>
          <div>
            <h3 className="text-base font-semibold text-slate-900">
              Install on Your Mobile Device
            </h3>
            <p className="text-xs sm:text-sm text-slate-600 mt-0.5">
              Add Objectives in Civil Engineering to your home screen for offline Concrete Technology mock tests anytime.
            </p>
          </div>
        </div>

        <button
          type="button"
          onClick={handleAction}
          className="min-h-[46px] px-5 py-2.5 rounded-xl bg-blue-700 hover:bg-blue-800 text-white text-sm font-semibold inline-flex items-center justify-center gap-2 transition-colors cursor-pointer whitespace-nowrap shrink-0 focus-visible:outline-2 focus-visible:outline-blue-600"
        >
          <Download className="w-4 h-4" />
          <span>{isInstallable ? "Install App" : "Add to Home Screen"}</span>
        </button>
      </div>

      {showGuide && (
        <InstallGuideModal
          isIOS={isIOS}
          isMobileBrowser={isMobileBrowser}
          onClose={() => setShowGuide(false)}
        />
      )}
    </>
  );
}

function InstallGuideModal({
  isIOS,
  isMobileBrowser,
  onClose,
}: {
  isIOS: boolean;
  isMobileBrowser: boolean;
  onClose: () => void;
}) {
  return (
    <div
      className="fixed inset-0 z-50 flex items-end sm:items-center justify-center bg-slate-950/50 backdrop-blur-sm p-0 sm:p-4"
      role="dialog"
      aria-modal="true"
      aria-labelledby="install-guide-title"
    >
      <div className="w-full sm:max-w-md bg-white rounded-t-3xl sm:rounded-2xl border border-slate-200 p-6 shadow-xl">
        <div
          className="w-10 h-1.5 bg-slate-200 rounded-full mx-auto mb-4 sm:hidden"
          aria-hidden="true"
        />

        <div className="flex items-start justify-between gap-4">
          <div className="flex items-center gap-3">
            <div className="w-10 h-10 rounded-xl bg-blue-50 text-blue-700 flex items-center justify-center shrink-0">
              <Smartphone className="w-5 h-5" aria-hidden="true" />
            </div>
            <div>
              <h3
                id="install-guide-title"
                className="text-lg font-semibold text-slate-900"
              >
                {isIOS ? "Install on iPhone / iPad" : "Install on Mobile Device"}
              </h3>
              <p className="text-xs text-slate-500">
                Runs full-screen with offline question access
              </p>
            </div>
          </div>

          <button
            type="button"
            onClick={onClose}
            aria-label="Close install instructions"
            className="min-h-[44px] min-w-[44px] flex items-center justify-center rounded-xl text-slate-500 hover:bg-slate-100 hover:text-slate-900 cursor-pointer"
          >
            <X className="w-5 h-5" />
          </button>
        </div>

        <div className="mt-5 space-y-3 text-sm text-slate-700 leading-relaxed">
          {isIOS ? (
            <ol className="space-y-2.5 list-decimal list-inside">
              <li>
                Open this app in <strong>Safari</strong> on your iPhone or iPad.
              </li>
              <li>
                Tap the{" "}
                <span className="inline-flex items-center gap-1 font-semibold text-blue-700">
                  <Share className="w-3.5 h-3.5" aria-hidden="true" />
                  Share
                </span>{" "}
                button in Safari&apos;s toolbar.
              </li>
              <li>
                Scroll down and tap <strong>Add to Home Screen</strong>, then tap{" "}
                <strong>Add</strong>.
              </li>
            </ol>
          ) : isMobileBrowser ? (
            <ol className="space-y-2.5 list-decimal list-inside">
              <li>
                Open the browser menu (three dots in the top-right corner of Chrome or Edge).
              </li>
              <li>
                Tap <strong>Install app</strong> or <strong>Add to Home screen</strong>.
              </li>
              <li>
                Confirm <strong>Install</strong> to launch it like a native app on your phone.
              </li>
            </ol>
          ) : (
            <div className="space-y-2.5">
              <p>
                Open the app URL on your Android phone (Chrome) or iPhone (Safari), then choose <strong>Install App</strong> or <strong>Add to Home Screen</strong> from your browser menu.
              </p>
              <p className="text-xs text-slate-500">
                Tip: If you are viewing inside an embedded preview frame, open the direct app link in a mobile browser tab to trigger one-tap installation.
              </p>
            </div>
          )}
        </div>

        <button
          type="button"
          onClick={onClose}
          className="mt-6 w-full min-h-[48px] rounded-xl bg-blue-700 hover:bg-blue-800 text-white text-sm font-semibold cursor-pointer transition-colors"
        >
          Got It
        </button>
      </div>
    </div>
  );
}
