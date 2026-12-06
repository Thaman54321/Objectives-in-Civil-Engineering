import {
  Building2,
  Compass,
  Droplets,
  Layers,
  Mountain,
  Route,
} from "lucide-react";

export function SubjectIcon({ subjectId, className = "w-5 h-5" }: { subjectId: string; className?: string }) {
  switch (subjectId) {
    case "concrete-technology":
      return <Layers className={className} aria-hidden="true" />;
    case "structural-engineering":
      return <Building2 className={className} aria-hidden="true" />;
    case "geotechnical-engineering":
      return <Mountain className={className} aria-hidden="true" />;
    case "transportation-engineering":
      return <Route className={className} aria-hidden="true" />;
    case "hydraulics-water-resources":
      return <Droplets className={className} aria-hidden="true" />;
    case "surveying-geomatics":
      return <Compass className={className} aria-hidden="true" />;
    default:
      return <Building2 className={className} aria-hidden="true" />;
  }
}
