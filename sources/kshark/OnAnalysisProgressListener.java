package kshark;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface OnAnalysisProgressListener {

    @Metadata
    public static final enum Step extends Enum<Step> {
        private static final /* synthetic */ Step[] $VALUES = null;
        public static final Step BUILDING_LEAK_TRACES = null;
        public static final Step COMPUTING_NATIVE_RETAINED_SIZE = null;
        public static final Step COMPUTING_RETAINED_SIZE = null;
        public static final Step EXTRACTING_METADATA = null;
        public static final Step FINDING_DOMINATORS = null;
        public static final Step FINDING_PATHS_TO_RETAINED_OBJECTS = null;
        public static final Step FINDING_RETAINED_OBJECTS = null;
        public static final Step INSPECTING_OBJECTS = null;
        public static final Step PARSING_HEAP_DUMP = null;
        public static final Step REPORTING_HEAP_ANALYSIS = null;

        private static final /* synthetic */ Step[] $values() {
            return new Step[]{PARSING_HEAP_DUMP, EXTRACTING_METADATA, FINDING_RETAINED_OBJECTS, FINDING_PATHS_TO_RETAINED_OBJECTS, FINDING_DOMINATORS, INSPECTING_OBJECTS, COMPUTING_NATIVE_RETAINED_SIZE, COMPUTING_RETAINED_SIZE, BUILDING_LEAK_TRACES, REPORTING_HEAP_ANALYSIS};
        }

        static {
            PARSING_HEAP_DUMP = new Step("PARSING_HEAP_DUMP", 0);
            EXTRACTING_METADATA = new Step("EXTRACTING_METADATA", 1);
            FINDING_RETAINED_OBJECTS = new Step("FINDING_RETAINED_OBJECTS", 2);
            FINDING_PATHS_TO_RETAINED_OBJECTS = new Step("FINDING_PATHS_TO_RETAINED_OBJECTS", 3);
            FINDING_DOMINATORS = new Step("FINDING_DOMINATORS", 4);
            INSPECTING_OBJECTS = new Step("INSPECTING_OBJECTS", 5);
            COMPUTING_NATIVE_RETAINED_SIZE = new Step("COMPUTING_NATIVE_RETAINED_SIZE", 6);
            COMPUTING_RETAINED_SIZE = new Step("COMPUTING_RETAINED_SIZE", 7);
            BUILDING_LEAK_TRACES = new Step("BUILDING_LEAK_TRACES", 8);
            REPORTING_HEAP_ANALYSIS = new Step("REPORTING_HEAP_ANALYSIS", 9);
            $VALUES = $values();
        }

        private Step(String r1, int r2) {
            super(r1, r2);
        }

        public static Step valueOf(String r1) {
            return (Step) Enum.valueOf(Step.class, r1);
        }

        public static Step[] values() {
            return (Step[]) $VALUES.clone();
        }
    }

    void a(@NotNull Step r1);
}
