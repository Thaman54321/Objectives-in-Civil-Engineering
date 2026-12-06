export interface CivilSubject {
  id: string;
  title: string;
  shortTitle: string;
  description: string;
  totalQuestions: number;
  examQuestionsCount: number;
  isAvailable: boolean;
  topics: string[];
}

export const CIVIL_SUBJECTS: CivilSubject[] = [
  {
    id: "concrete-technology",
    title: "Concrete Technology",
    shortTitle: "Concrete",
    description:
      "Cement hydration, aggregates, mixing water, fresh concrete workability, cube strength, and durability.",
    totalQuestions: 50,
    examQuestionsCount: 10,
    isAvailable: true,
    topics: [
      "Cement & Hydration",
      "Aggregates & Water",
      "Fresh Concrete & Workability",
      "Hardened Concrete & Strength",
    ],
  },
  {
    id: "structural-engineering",
    title: "Structural Engineering",
    shortTitle: "Structural",
    description:
      "Bending moments, RCC design principles, steel trusses, indeterminate frames, and seismic resistance.",
    totalQuestions: 0,
    examQuestionsCount: 10,
    isAvailable: false,
    topics: ["Structural Analysis", "RCC Design", "Steel Structures"],
  },
  {
    id: "geotechnical-engineering",
    title: "Geotechnical Engineering",
    shortTitle: "Geotech",
    description:
      "Soil classification, shear strength, consolidation, bearing capacity, and shallow or deep foundations.",
    totalQuestions: 0,
    examQuestionsCount: 10,
    isAvailable: false,
    topics: ["Soil Mechanics", "Foundation Design", "Slope Stability"],
  },
  {
    id: "transportation-engineering",
    title: "Transportation Engineering",
    shortTitle: "Transport",
    description:
      "Geometric highway design, flexible and rigid pavements, traffic capacity, and bituminous mix testing.",
    totalQuestions: 0,
    examQuestionsCount: 10,
    isAvailable: false,
    topics: ["Highway Geometry", "Pavement Materials", "Traffic Flow"],
  },
  {
    id: "hydraulics-water-resources",
    title: "Hydraulics & Water Resources",
    shortTitle: "Hydraulics",
    description:
      "Open-channel flow, pipe networks, hydrology, dams, spillways, and irrigation canal design.",
    totalQuestions: 0,
    examQuestionsCount: 10,
    isAvailable: false,
    topics: ["Fluid Mechanics", "Open Channel Flow", "Hydrology"],
  },
  {
    id: "surveying-geomatics",
    title: "Surveying & Geomatics",
    shortTitle: "Surveying",
    description:
      "Leveling, traversing, theodolite observations, curve setting, and modern total station mapping.",
    totalQuestions: 0,
    examQuestionsCount: 10,
    isAvailable: false,
    topics: ["Leveling & Contours", "Theodolite Traversing", "Curves"],
  },
];
