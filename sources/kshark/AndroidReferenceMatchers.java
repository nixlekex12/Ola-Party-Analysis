package kshark;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract enum AndroidReferenceMatchers extends Enum<AndroidReferenceMatchers> {
    private static final /* synthetic */ AndroidReferenceMatchers[] $VALUES = null;
    public static final AndroidReferenceMatchers ACCESSIBILITY_ITERATORS = null;
    public static final AndroidReferenceMatchers ACCESSIBILITY_NODE_ID_MANAGER = null;
    public static final AndroidReferenceMatchers ACCESSIBILITY_NODE_INFO__MORIGINALTEXT = null;
    public static final AndroidReferenceMatchers ACCOUNT_MANAGER = null;
    public static final AndroidReferenceMatchers ACTIVITY_CHOOSE_MODEL = null;
    public static final AndroidReferenceMatchers ACTIVITY_CLIENT_RECORD__NEXT_IDLE = null;
    public static final AndroidReferenceMatchers ACTIVITY_MANAGER_MCONTEXT = null;

    @NotNull
    private static final Function1<AndroidBuildMirror, Boolean> ALWAYS = null;
    public static final AndroidReferenceMatchers APPLICATION_PACKAGE_MANAGER__HAS_SYSTEM_FEATURE_QUERY = null;
    public static final AndroidReferenceMatchers APP_WIDGET_HOST_CALLBACKS = null;
    public static final AndroidReferenceMatchers ASSIST_STRUCTURE = null;
    public static final AndroidReferenceMatchers AUDIO_MANAGER = null;
    public static final AndroidReferenceMatchers AUDIO_MANAGER__MCONTEXT_STATIC = null;
    public static final AndroidReferenceMatchers AW_RESOURCE__SRESOURCES = null;
    public static final AndroidReferenceMatchers BACKDROP_FRAME_RENDERER__MDECORVIEW = null;
    public static final AndroidReferenceMatchers BIOMETRIC_PROMPT = null;
    public static final AndroidReferenceMatchers BLOCKING_QUEUE = null;
    public static final AndroidReferenceMatchers BUBBLE_POPUP_HELPER__SHELPER = null;
    public static final AndroidReferenceMatchers CLIPBOARD_EX_MANAGER = null;
    public static final AndroidReferenceMatchers CLIPBOARD_UI_MANAGER__SINSTANCE = null;
    public static final AndroidReferenceMatchers CONNECTIVITY_MANAGER__SINSTANCE = null;
    public static final AndroidReferenceMatchers CONTROLLED_INPUT_CONNECTION_WRAPPER = null;

    @NotNull
    public static final Companion Companion = null;
    public static final AndroidReferenceMatchers DEVICE_POLICY_MANAGER__SETTINGS_OBSERVER = null;
    public static final AndroidReferenceMatchers EDITTEXT_BLINK_MESSAGEQUEUE = null;
    public static final AndroidReferenceMatchers EVENT_RECEIVER__MMESSAGE_QUEUE = null;
    public static final AndroidReferenceMatchers EXTENDED_STATUS_BAR_MANAGER = null;
    public static final AndroidReferenceMatchers FINALIZER_WATCHDOG_DAEMON = null;
    public static final AndroidReferenceMatchers GESTURE_BOOST_MANAGER = null;
    public static final AndroidReferenceMatchers INPUT_METHOD_MANAGER_IS_TERRIBLE = null;
    public static final AndroidReferenceMatchers INSTRUMENTATION_RECOMMEND_ACTIVITY = null;
    public static final AndroidReferenceMatchers IREQUEST_FINISH_CALLBACK = null;
    public static final AndroidReferenceMatchers LAYOUT_TRANSITION = null;
    public static final AndroidReferenceMatchers LEAK_CANARY_HEAP_DUMPER = null;
    public static final AndroidReferenceMatchers LEAK_CANARY_INTERNAL = null;
    public static final AndroidReferenceMatchers LEAK_CANARY_THREAD = null;
    public static final AndroidReferenceMatchers LGCONTEXT__MCONTEXT = null;
    public static final AndroidReferenceMatchers MAGNIFIER = null;
    public static final AndroidReferenceMatchers MAIN = null;
    public static final AndroidReferenceMatchers MAPPER_CLIENT = null;
    public static final AndroidReferenceMatchers MEDIA_PROJECTION_CALLBACK = null;
    public static final AndroidReferenceMatchers MEDIA_SCANNER_CONNECTION = null;
    public static final AndroidReferenceMatchers MEDIA_SESSION_LEGACY_HELPER__SINSTANCE = null;
    public static final AndroidReferenceMatchers MULTI_WINDOW_DECOR_SUPPORT__MWINDOW = null;
    public static final AndroidReferenceMatchers OEM_SCENE_CALL_BLOCKER = null;
    public static final AndroidReferenceMatchers PERSONA_MANAGER = null;
    public static final AndroidReferenceMatchers RAZER_TEXT_KEY_LISTENER__MCONTEXT = null;
    public static final AndroidReferenceMatchers REFERENCES = null;
    public static final AndroidReferenceMatchers RESOURCES__MCONTEXT = null;
    public static final AndroidReferenceMatchers SEM_APP_ICON_SOLUTION = null;
    public static final AndroidReferenceMatchers SEM_CLIPBOARD_MANAGER__MCONTEXT = null;
    public static final AndroidReferenceMatchers SEM_EMERGENCY_MANAGER__MCONTEXT = null;
    public static final AndroidReferenceMatchers SEM_PERSONA_MANAGER = null;
    public static final AndroidReferenceMatchers SMART_COVER_MANAGER = null;
    public static final AndroidReferenceMatchers SPAN_CONTROLLER = null;
    public static final AndroidReferenceMatchers SPEECH_RECOGNIZER = null;
    public static final AndroidReferenceMatchers SPELL_CHECKER = null;
    public static final AndroidReferenceMatchers SPELL_CHECKER_SESSION = null;
    public static final AndroidReferenceMatchers SPEN_GESTURE_MANAGER = null;
    public static final AndroidReferenceMatchers STATIC_MTARGET_VIEW = null;
    public static final AndroidReferenceMatchers SYSTEM_SENSOR_MANAGER__MAPPCONTEXTIMPL = null;
    public static final AndroidReferenceMatchers TEXT_LINE__SCACHED = null;
    public static final AndroidReferenceMatchers TEXT_TO_SPEECH = null;
    public static final AndroidReferenceMatchers TEXT_VIEW__MLAST_HOVERED_VIEW = null;
    public static final AndroidReferenceMatchers TOAST_TN = null;
    public static final AndroidReferenceMatchers USER_MANAGER__SINSTANCE = null;
    public static final AndroidReferenceMatchers VIEWLOCATIONHOLDER_ROOT = null;
    public static final AndroidReferenceMatchers VIEW_CONFIGURATION__MCONTEXT = null;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ q g(Companion r0, String r1, String r2, String r3, Function1 r4, int r5, Object r6) {
            if ((r5 & 4) == 0) goto L6;
            r3 = "";
        L6:
            if ((r5 & 8) == 0) goto L9;
            r4 = AndroidReferenceMatchers.access$getALWAYS$cp();
        L9:
            return r0.f(r1, r2, r3, r4);
        }

        private final q h(ReferencePattern r3, String r4, final Function1<? super AndroidBuildMirror, Boolean> r5) {
            return new q(r3, r4, new AndroidReferenceMatchers$Companion$libraryLeak$1(r5));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ q j(Companion r0, String r1, String r2, Function1 r3, int r4, Object r5) {
            if ((r4 & 2) == 0) goto L6;
            r2 = "";
        L6:
            if ((r4 & 4) == 0) goto L9;
            r3 = AndroidReferenceMatchers.access$getALWAYS$cp();
        L9:
            return r0.i(r1, r2, r3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ q l(Companion r0, String r1, String r2, String r3, Function1 r4, int r5, Object r6) {
            if ((r5 & 4) == 0) goto L6;
            r3 = "";
        L6:
            if ((r5 & 8) == 0) goto L9;
            r4 = AndroidReferenceMatchers.access$getALWAYS$cp();
        L9:
            return r0.k(r1, r2, r3, r4);
        }

        @JvmStatic
        @NotNull
        public final List<y> a(@NotNull Set<? extends AndroidReferenceMatchers> r3) {
            Intrinsics.checkNotNullParameter(r3, "referenceMatchers");
            ArrayList r0 = new ArrayList();
            Iterator<T> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            ((AndroidReferenceMatchers) r4.next()).add$shark(r0);
            goto L4
        L6:
            return r0;
        }

        @NotNull
        public final List<y> b() {
            EnumSet r0 = EnumSet.allOf(AndroidReferenceMatchers.class);
            Intrinsics.checkNotNullExpressionValue(r0, "allOf(AndroidReferenceMatchers::class.java)");
            return a(r0);
        }

        @NotNull
        public final List<y> c() {
            EnumSet r0 = EnumSet.of(AndroidReferenceMatchers.REFERENCES, AndroidReferenceMatchers.FINALIZER_WATCHDOG_DAEMON, AndroidReferenceMatchers.MAIN, AndroidReferenceMatchers.LEAK_CANARY_THREAD, AndroidReferenceMatchers.EVENT_RECEIVER__MMESSAGE_QUEUE);
            Intrinsics.checkNotNullExpressionValue(r0, "of(\n          REFERENCES…_MMESSAGE_QUEUE\n        )");
            return a(r0);
        }

        @JvmStatic
        @NotNull
        public final p d(@NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, "className");
            Intrinsics.checkNotNullParameter(r4, "fieldName");
            return new p(new ReferencePattern.InstanceFieldPattern(r3, r4));
        }

        @JvmStatic
        @NotNull
        public final p e(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "threadName");
            return new p(new ReferencePattern.JavaLocalPattern(r3));
        }

        @JvmStatic
        @NotNull
        public final q f(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull Function1<? super AndroidBuildMirror, Boolean> r5) {
            Intrinsics.checkNotNullParameter(r2, "className");
            Intrinsics.checkNotNullParameter(r3, "fieldName");
            Intrinsics.checkNotNullParameter(r4, "description");
            Intrinsics.checkNotNullParameter(r5, "patternApplies");
            return h(new ReferencePattern.InstanceFieldPattern(r2, r3), r4, r5);
        }

        @JvmStatic
        @NotNull
        public final q i(@NotNull String r2, @NotNull String r3, @NotNull Function1<? super AndroidBuildMirror, Boolean> r4) {
            Intrinsics.checkNotNullParameter(r2, "className");
            Intrinsics.checkNotNullParameter(r3, "description");
            Intrinsics.checkNotNullParameter(r4, "patternApplies");
            return h(new ReferencePattern.NativeGlobalVariablePattern(r2), r3, r4);
        }

        @JvmStatic
        @NotNull
        public final q k(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull Function1<? super AndroidBuildMirror, Boolean> r5) {
            Intrinsics.checkNotNullParameter(r2, "className");
            Intrinsics.checkNotNullParameter(r3, "fieldName");
            Intrinsics.checkNotNullParameter(r4, "description");
            Intrinsics.checkNotNullParameter(r5, "patternApplies");
            return h(new ReferencePattern.StaticFieldPattern(r2, r3), r4, r5);
        }
    }

    private static final /* synthetic */ AndroidReferenceMatchers[] $values() {
        return new AndroidReferenceMatchers[]{IREQUEST_FINISH_CALLBACK, ACTIVITY_CLIENT_RECORD__NEXT_IDLE, SPAN_CONTROLLER, MEDIA_SESSION_LEGACY_HELPER__SINSTANCE, TEXT_LINE__SCACHED, BLOCKING_QUEUE, INPUT_METHOD_MANAGER_IS_TERRIBLE, LAYOUT_TRANSITION, SPELL_CHECKER_SESSION, SPELL_CHECKER, ACTIVITY_CHOOSE_MODEL, MEDIA_PROJECTION_CALLBACK, SPEECH_RECOGNIZER, ACCOUNT_MANAGER, MEDIA_SCANNER_CONNECTION, USER_MANAGER__SINSTANCE, APP_WIDGET_HOST_CALLBACKS, AUDIO_MANAGER, EDITTEXT_BLINK_MESSAGEQUEUE, CONNECTIVITY_MANAGER__SINSTANCE, ACCESSIBILITY_NODE_INFO__MORIGINALTEXT, ASSIST_STRUCTURE, ACCESSIBILITY_ITERATORS, BIOMETRIC_PROMPT, MAGNIFIER, BACKDROP_FRAME_RENDERER__MDECORVIEW, VIEWLOCATIONHOLDER_ROOT, ACCESSIBILITY_NODE_ID_MANAGER, TEXT_TO_SPEECH, CONTROLLED_INPUT_CONNECTION_WRAPPER, TOAST_TN, APPLICATION_PACKAGE_MANAGER__HAS_SYSTEM_FEATURE_QUERY, SPEN_GESTURE_MANAGER, CLIPBOARD_UI_MANAGER__SINSTANCE, SEM_CLIPBOARD_MANAGER__MCONTEXT, CLIPBOARD_EX_MANAGER, SEM_EMERGENCY_MANAGER__MCONTEXT, SEM_PERSONA_MANAGER, SEM_APP_ICON_SOLUTION, AW_RESOURCE__SRESOURCES, TEXT_VIEW__MLAST_HOVERED_VIEW, PERSONA_MANAGER, RESOURCES__MCONTEXT, VIEW_CONFIGURATION__MCONTEXT, AUDIO_MANAGER__MCONTEXT_STATIC, ACTIVITY_MANAGER_MCONTEXT, STATIC_MTARGET_VIEW, MULTI_WINDOW_DECOR_SUPPORT__MWINDOW, GESTURE_BOOST_MANAGER, BUBBLE_POPUP_HELPER__SHELPER, LGCONTEXT__MCONTEXT, SMART_COVER_MANAGER, MAPPER_CLIENT, SYSTEM_SENSOR_MANAGER__MAPPCONTEXTIMPL, INSTRUMENTATION_RECOMMEND_ACTIVITY, DEVICE_POLICY_MANAGER__SETTINGS_OBSERVER, EXTENDED_STATUS_BAR_MANAGER, OEM_SCENE_CALL_BLOCKER, RAZER_TEXT_KEY_LISTENER__MCONTEXT, REFERENCES, FINALIZER_WATCHDOG_DAEMON, MAIN, LEAK_CANARY_THREAD, LEAK_CANARY_HEAP_DUMPER, LEAK_CANARY_INTERNAL, EVENT_RECEIVER__MMESSAGE_QUEUE};
    }

    static {
        final String r1 = "IREQUEST_FINISH_CALLBACK";
        final int r2 = 0;
        IREQUEST_FINISH_CALLBACK = new IREQUEST_FINISH_CALLBACK(r1, r2);
        final String r3 = "ACTIVITY_CLIENT_RECORD__NEXT_IDLE";
        final int r4 = 1;
        ACTIVITY_CLIENT_RECORD__NEXT_IDLE = new ACTIVITY_CLIENT_RECORD__NEXT_IDLE(r3, r4);
        final String r5 = "SPAN_CONTROLLER";
        final int r6 = 2;
        SPAN_CONTROLLER = new SPAN_CONTROLLER(r5, r6);
        final String r7 = "MEDIA_SESSION_LEGACY_HELPER__SINSTANCE";
        final int r8 = 3;
        MEDIA_SESSION_LEGACY_HELPER__SINSTANCE = new MEDIA_SESSION_LEGACY_HELPER__SINSTANCE(r7, r8);
        final String r9 = "TEXT_LINE__SCACHED";
        final int r10 = 4;
        TEXT_LINE__SCACHED = new TEXT_LINE__SCACHED(r9, r10);
        final String r11 = "BLOCKING_QUEUE";
        final int r12 = 5;
        BLOCKING_QUEUE = new BLOCKING_QUEUE(r11, r12);
        final String r13 = "INPUT_METHOD_MANAGER_IS_TERRIBLE";
        final int r14 = 6;
        INPUT_METHOD_MANAGER_IS_TERRIBLE = new INPUT_METHOD_MANAGER_IS_TERRIBLE(r13, r14);
        final String r15 = "LAYOUT_TRANSITION";
        final int r16 = 7;
        LAYOUT_TRANSITION = new LAYOUT_TRANSITION(r15, r16);
        final String r17 = "SPELL_CHECKER_SESSION";
        final int r18 = 8;
        SPELL_CHECKER_SESSION = new SPELL_CHECKER_SESSION(r17, r18);
        final String r19 = "SPELL_CHECKER";
        final int r20 = 9;
        SPELL_CHECKER = new SPELL_CHECKER(r19, r20);
        final String r21 = "ACTIVITY_CHOOSE_MODEL";
        final int r22 = 10;
        ACTIVITY_CHOOSE_MODEL = new ACTIVITY_CHOOSE_MODEL(r21, r22);
        final String r23 = "MEDIA_PROJECTION_CALLBACK";
        final int r24 = 11;
        MEDIA_PROJECTION_CALLBACK = new MEDIA_PROJECTION_CALLBACK(r23, r24);
        final String r25 = "SPEECH_RECOGNIZER";
        final int r26 = 12;
        SPEECH_RECOGNIZER = new SPEECH_RECOGNIZER(r25, r26);
        final String r27 = "ACCOUNT_MANAGER";
        final int r28 = 13;
        ACCOUNT_MANAGER = new ACCOUNT_MANAGER(r27, r28);
        final String r29 = "MEDIA_SCANNER_CONNECTION";
        final int r30 = 14;
        MEDIA_SCANNER_CONNECTION = new MEDIA_SCANNER_CONNECTION(r29, r30);
        final String r31 = "USER_MANAGER__SINSTANCE";
        final int r32 = 15;
        USER_MANAGER__SINSTANCE = new USER_MANAGER__SINSTANCE(r31, r32);
        final String r33 = "APP_WIDGET_HOST_CALLBACKS";
        final int r34 = 16;
        APP_WIDGET_HOST_CALLBACKS = new APP_WIDGET_HOST_CALLBACKS(r33, r34);
        final String r35 = "AUDIO_MANAGER";
        final int r36 = 17;
        AUDIO_MANAGER = new AUDIO_MANAGER(r35, r36);
        final String r37 = "EDITTEXT_BLINK_MESSAGEQUEUE";
        final int r38 = 18;
        EDITTEXT_BLINK_MESSAGEQUEUE = new EDITTEXT_BLINK_MESSAGEQUEUE(r37, r38);
        final String r39 = "CONNECTIVITY_MANAGER__SINSTANCE";
        final int r40 = 19;
        CONNECTIVITY_MANAGER__SINSTANCE = new CONNECTIVITY_MANAGER__SINSTANCE(r39, r40);
        final String r41 = "ACCESSIBILITY_NODE_INFO__MORIGINALTEXT";
        final int r42 = 20;
        ACCESSIBILITY_NODE_INFO__MORIGINALTEXT = new ACCESSIBILITY_NODE_INFO__MORIGINALTEXT(r41, r42);
        final String r43 = "ASSIST_STRUCTURE";
        final int r44 = 21;
        ASSIST_STRUCTURE = new ASSIST_STRUCTURE(r43, r44);
        final String r45 = "ACCESSIBILITY_ITERATORS";
        final int r46 = 22;
        ACCESSIBILITY_ITERATORS = new ACCESSIBILITY_ITERATORS(r45, r46);
        final String r47 = "BIOMETRIC_PROMPT";
        final int r48 = 23;
        BIOMETRIC_PROMPT = new BIOMETRIC_PROMPT(r47, r48);
        final String r49 = "MAGNIFIER";
        final int r50 = 24;
        MAGNIFIER = new MAGNIFIER(r49, r50);
        final String r51 = "BACKDROP_FRAME_RENDERER__MDECORVIEW";
        final int r52 = 25;
        BACKDROP_FRAME_RENDERER__MDECORVIEW = new BACKDROP_FRAME_RENDERER__MDECORVIEW(r51, r52);
        final String r53 = "VIEWLOCATIONHOLDER_ROOT";
        final int r54 = 26;
        VIEWLOCATIONHOLDER_ROOT = new VIEWLOCATIONHOLDER_ROOT(r53, r54);
        final String r55 = "ACCESSIBILITY_NODE_ID_MANAGER";
        final int r56 = 27;
        ACCESSIBILITY_NODE_ID_MANAGER = new ACCESSIBILITY_NODE_ID_MANAGER(r55, r56);
        final String r57 = "TEXT_TO_SPEECH";
        final int r58 = 28;
        TEXT_TO_SPEECH = new TEXT_TO_SPEECH(r57, r58);
        final String r59 = "CONTROLLED_INPUT_CONNECTION_WRAPPER";
        final int r60 = 29;
        CONTROLLED_INPUT_CONNECTION_WRAPPER = new CONTROLLED_INPUT_CONNECTION_WRAPPER(r59, r60);
        final String r61 = "TOAST_TN";
        final int r62 = 30;
        TOAST_TN = new TOAST_TN(r61, r62);
        final String r63 = "APPLICATION_PACKAGE_MANAGER__HAS_SYSTEM_FEATURE_QUERY";
        final int r64 = 31;
        APPLICATION_PACKAGE_MANAGER__HAS_SYSTEM_FEATURE_QUERY = new APPLICATION_PACKAGE_MANAGER__HAS_SYSTEM_FEATURE_QUERY(r63, r64);
        final String r65 = "SPEN_GESTURE_MANAGER";
        final int r66 = 32;
        SPEN_GESTURE_MANAGER = new SPEN_GESTURE_MANAGER(r65, r66);
        final String r67 = "CLIPBOARD_UI_MANAGER__SINSTANCE";
        final int r68 = 33;
        CLIPBOARD_UI_MANAGER__SINSTANCE = new CLIPBOARD_UI_MANAGER__SINSTANCE(r67, r68);
        final String r69 = "SEM_CLIPBOARD_MANAGER__MCONTEXT";
        final int r70 = 34;
        SEM_CLIPBOARD_MANAGER__MCONTEXT = new SEM_CLIPBOARD_MANAGER__MCONTEXT(r69, r70);
        final String r71 = "CLIPBOARD_EX_MANAGER";
        final int r72 = 35;
        CLIPBOARD_EX_MANAGER = new CLIPBOARD_EX_MANAGER(r71, r72);
        final String r73 = "SEM_EMERGENCY_MANAGER__MCONTEXT";
        final int r74 = 36;
        SEM_EMERGENCY_MANAGER__MCONTEXT = new SEM_EMERGENCY_MANAGER__MCONTEXT(r73, r74);
        final String r75 = "SEM_PERSONA_MANAGER";
        final int r76 = 37;
        SEM_PERSONA_MANAGER = new SEM_PERSONA_MANAGER(r75, r76);
        final String r77 = "SEM_APP_ICON_SOLUTION";
        final int r78 = 38;
        SEM_APP_ICON_SOLUTION = new SEM_APP_ICON_SOLUTION(r77, r78);
        final String r79 = "AW_RESOURCE__SRESOURCES";
        final int r80 = 39;
        AW_RESOURCE__SRESOURCES = new AW_RESOURCE__SRESOURCES(r79, r80);
        final String r81 = "TEXT_VIEW__MLAST_HOVERED_VIEW";
        final int r82 = 40;
        TEXT_VIEW__MLAST_HOVERED_VIEW = new TEXT_VIEW__MLAST_HOVERED_VIEW(r81, r82);
        final String r83 = "PERSONA_MANAGER";
        final int r84 = 41;
        PERSONA_MANAGER = new PERSONA_MANAGER(r83, r84);
        final String r85 = "RESOURCES__MCONTEXT";
        final int r86 = 42;
        RESOURCES__MCONTEXT = new RESOURCES__MCONTEXT(r85, r86);
        final String r87 = "VIEW_CONFIGURATION__MCONTEXT";
        final int r88 = 43;
        VIEW_CONFIGURATION__MCONTEXT = new VIEW_CONFIGURATION__MCONTEXT(r87, r88);
        final String r89 = "AUDIO_MANAGER__MCONTEXT_STATIC";
        final int r90 = 44;
        AUDIO_MANAGER__MCONTEXT_STATIC = new AUDIO_MANAGER__MCONTEXT_STATIC(r89, r90);
        final String r91 = "ACTIVITY_MANAGER_MCONTEXT";
        final int r92 = 45;
        ACTIVITY_MANAGER_MCONTEXT = new ACTIVITY_MANAGER_MCONTEXT(r91, r92);
        final String r93 = "STATIC_MTARGET_VIEW";
        final int r94 = 46;
        STATIC_MTARGET_VIEW = new STATIC_MTARGET_VIEW(r93, r94);
        final String r95 = "MULTI_WINDOW_DECOR_SUPPORT__MWINDOW";
        final int r96 = 47;
        MULTI_WINDOW_DECOR_SUPPORT__MWINDOW = new MULTI_WINDOW_DECOR_SUPPORT__MWINDOW(r95, r96);
        final String r97 = "GESTURE_BOOST_MANAGER";
        final int r98 = 48;
        GESTURE_BOOST_MANAGER = new GESTURE_BOOST_MANAGER(r97, r98);
        final String r99 = "BUBBLE_POPUP_HELPER__SHELPER";
        final int r100 = 49;
        BUBBLE_POPUP_HELPER__SHELPER = new BUBBLE_POPUP_HELPER__SHELPER(r99, r100);
        final String r101 = "LGCONTEXT__MCONTEXT";
        final int r102 = 50;
        LGCONTEXT__MCONTEXT = new LGCONTEXT__MCONTEXT(r101, r102);
        final String r103 = "SMART_COVER_MANAGER";
        final int r104 = 51;
        SMART_COVER_MANAGER = new SMART_COVER_MANAGER(r103, r104);
        final String r105 = "MAPPER_CLIENT";
        final int r106 = 52;
        MAPPER_CLIENT = new MAPPER_CLIENT(r105, r106);
        final String r107 = "SYSTEM_SENSOR_MANAGER__MAPPCONTEXTIMPL";
        final int r108 = 53;
        SYSTEM_SENSOR_MANAGER__MAPPCONTEXTIMPL = new SYSTEM_SENSOR_MANAGER__MAPPCONTEXTIMPL(r107, r108);
        final String r109 = "INSTRUMENTATION_RECOMMEND_ACTIVITY";
        final int r110 = 54;
        INSTRUMENTATION_RECOMMEND_ACTIVITY = new INSTRUMENTATION_RECOMMEND_ACTIVITY(r109, r110);
        final String r111 = "DEVICE_POLICY_MANAGER__SETTINGS_OBSERVER";
        final int r112 = 55;
        DEVICE_POLICY_MANAGER__SETTINGS_OBSERVER = new DEVICE_POLICY_MANAGER__SETTINGS_OBSERVER(r111, r112);
        final String r113 = "EXTENDED_STATUS_BAR_MANAGER";
        final int r114 = 56;
        EXTENDED_STATUS_BAR_MANAGER = new EXTENDED_STATUS_BAR_MANAGER(r113, r114);
        final String r115 = "OEM_SCENE_CALL_BLOCKER";
        final int r116 = 57;
        OEM_SCENE_CALL_BLOCKER = new OEM_SCENE_CALL_BLOCKER(r115, r116);
        final String r117 = "RAZER_TEXT_KEY_LISTENER__MCONTEXT";
        final int r118 = 58;
        RAZER_TEXT_KEY_LISTENER__MCONTEXT = new RAZER_TEXT_KEY_LISTENER__MCONTEXT(r117, r118);
        final String r119 = "REFERENCES";
        final int r120 = 59;
        REFERENCES = new REFERENCES(r119, r120);
        final String r121 = "FINALIZER_WATCHDOG_DAEMON";
        final int r122 = 60;
        FINALIZER_WATCHDOG_DAEMON = new FINALIZER_WATCHDOG_DAEMON(r121, r122);
        final String r123 = "MAIN";
        final int r124 = 61;
        MAIN = new MAIN(r123, r124);
        final String r125 = "LEAK_CANARY_THREAD";
        final int r126 = 62;
        LEAK_CANARY_THREAD = new LEAK_CANARY_THREAD(r125, r126);
        final String r127 = "LEAK_CANARY_HEAP_DUMPER";
        final int r128 = 63;
        LEAK_CANARY_HEAP_DUMPER = new LEAK_CANARY_HEAP_DUMPER(r127, r128);
        final String r129 = "LEAK_CANARY_INTERNAL";
        final int r130 = 64;
        LEAK_CANARY_INTERNAL = new LEAK_CANARY_INTERNAL(r129, r130);
        final String r131 = "EVENT_RECEIVER__MMESSAGE_QUEUE";
        final int r132 = 65;
        EVENT_RECEIVER__MMESSAGE_QUEUE = new EVENT_RECEIVER__MMESSAGE_QUEUE(r131, r132);
        $VALUES = $values();
        Companion = new Companion(null);
        ALWAYS = AndroidReferenceMatchers$Companion$ALWAYS$1.INSTANCE;
    }

    private AndroidReferenceMatchers(String r1, int r2) {
        super(r1, r2);
    }

    public /* synthetic */ AndroidReferenceMatchers(String r1, int r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    public static final /* synthetic */ Function1 access$getALWAYS$cp() {
        return ALWAYS;
    }

    @JvmStatic
    @NotNull
    public static final List<y> buildKnownReferences(@NotNull Set<? extends AndroidReferenceMatchers> r1) {
        return Companion.a(r1);
    }

    @NotNull
    public static final List<y> getAppDefaults() {
        return Companion.b();
    }

    @NotNull
    public static final List<y> getIgnoredReferencesOnly() {
        return Companion.c();
    }

    @JvmStatic
    @NotNull
    public static final p ignoredInstanceField(@NotNull String r1, @NotNull String r2) {
        return Companion.d(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final p ignoredJavaLocal(@NotNull String r1) {
        return Companion.e(r1);
    }

    @JvmStatic
    @NotNull
    public static final q instanceFieldLeak(@NotNull String r1, @NotNull String r2, @NotNull String r3, @NotNull Function1<? super AndroidBuildMirror, Boolean> r4) {
        return Companion.f(r1, r2, r3, r4);
    }

    @JvmStatic
    @NotNull
    public static final q nativeGlobalVariableLeak(@NotNull String r1, @NotNull String r2, @NotNull Function1<? super AndroidBuildMirror, Boolean> r3) {
        return Companion.i(r1, r2, r3);
    }

    @JvmStatic
    @NotNull
    public static final q staticFieldLeak(@NotNull String r1, @NotNull String r2, @NotNull String r3, @NotNull Function1<? super AndroidBuildMirror, Boolean> r4) {
        return Companion.k(r1, r2, r3, r4);
    }

    public static AndroidReferenceMatchers valueOf(String r1) {
        return (AndroidReferenceMatchers) Enum.valueOf(AndroidReferenceMatchers.class, r1);
    }

    public static AndroidReferenceMatchers[] values() {
        return (AndroidReferenceMatchers[]) $VALUES.clone();
    }

    public abstract void add$shark(@NotNull List<y> r1);
}
