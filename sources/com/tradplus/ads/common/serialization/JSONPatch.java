package com.tradplus.ads.common.serialization;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.tradplus.ads.common.serialization.annotation.JSONField;
import com.tradplus.ads.common.serialization.annotation.JSONType;
import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.serialization.parser.JSONLexerBase;

/* JADX INFO: loaded from: classes4.dex */
public class JSONPatch {

    /* JADX INFO: renamed from: com.tradplus.ads.common.serialization.JSONPatch$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tradplus$ads$common$serialization$JSONPatch$OperationType = null;

        static {
            int[] r0 = new int[OperationType.values().length];
            $SwitchMap$com$tradplus$ads$common$serialization$JSONPatch$OperationType = r0;
            r0[OperationType.add.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L16:
            $SwitchMap$com$tradplus$ads$common$serialization$JSONPatch$OperationType[OperationType.replace.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L20:
            $SwitchMap$com$tradplus$ads$common$serialization$JSONPatch$OperationType[OperationType.remove.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L26:
            $SwitchMap$com$tradplus$ads$common$serialization$JSONPatch$OperationType[OperationType.copy.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L18:
            $SwitchMap$com$tradplus$ads$common$serialization$JSONPatch$OperationType[OperationType.move.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L22:
            $SwitchMap$com$tradplus$ads$common$serialization$JSONPatch$OperationType[OperationType.test.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    @JSONType(orders = {"op", RemoteMessageConst.FROM, "path", "value"})
    public static class Operation {
        public String from;
        public String path;

        @JSONField(name = "op")
        public OperationType type;
        public Object value;

        public Operation() {
        }
    }

    public static final enum OperationType extends Enum<OperationType> {
        private static final /* synthetic */ OperationType[] $VALUES = null;
        public static final OperationType add = null;
        public static final OperationType copy = null;
        public static final OperationType move = null;
        public static final OperationType remove = null;
        public static final OperationType replace = null;
        public static final OperationType test = null;

        private static /* synthetic */ OperationType[] $values() {
            return new OperationType[]{add, remove, replace, move, copy, test};
        }

        static {
            add = new OperationType("add", 0);
            remove = new OperationType("remove", 1);
            replace = new OperationType("replace", 2);
            move = new OperationType("move", 3);
            copy = new OperationType("copy", 4);
            test = new OperationType("test", 5);
            $VALUES = $values();
        }

        private OperationType(String r1, int r2) {
            super(r1, r2);
        }

        public static OperationType valueOf(String r1) {
            return (OperationType) Enum.valueOf(OperationType.class, r1);
        }

        public static OperationType[] values() {
            return (OperationType[]) $VALUES.clone();
        }
    }

    public JSONPatch() {
    }

    public static Object apply(Object r10, String r11) {
        boolean r1 = false;
        if (isObject(r11) == false) goto L5;
        Operation[] r0 = {(Operation) JSON.parseObject(r11, Operation.class)};
    L6:
        int r12 = r0.length;
        int r3 = 0;
    L7:
        if (r3 >= r12) goto L32;
        Operation r4 = r0[r3];
        JSONPath r5 = JSONPath.compile(r4.path);
        switch(AnonymousClass1.$SwitchMap$com$tradplus$ads$common$serialization$JSONPatch$OperationType[r4.type.ordinal()]) {
            case 1: goto L30;
            case 2: goto L29;
            case 3: goto L28;
            case 4: goto L20;
            case 5: goto L20;
            case 6: goto L11;
            default: goto L31;
        };
    L20:
        JSONPath r6 = JSONPath.compile(r4.from);
        Object r7 = r6.eval(r10);
        if (r4.type == OperationType.move) goto L23;
    L27:
        r5.set(r10, r7);
        goto L31
    L23:
        if (r6.remove(r10) == true) goto L27;
        throw new JSONException("json patch move error : " + r4.from + " -> " + r4.path);
    L28:
        r5.remove(r10);
        goto L31
    L29:
        r5.patchAdd(r10, r4.value, true);
        goto L31
    L30:
        r5.patchAdd(r10, r4.value, false);
        goto L31
    L11:
        Object r13 = r5.eval(r10);
        if (r13 != null) goto L19;
        if (r4.value != null) goto L17;
        r1 = true;
    L17:
        return Boolean.valueOf(r1);
    L19:
        return Boolean.valueOf(r13.equals(r4.value));
    L31:
        r3 = r3 + 1;
        goto L7
    L32:
        return r10;
    L5:
        r0 = (Operation[]) JSON.parseObject(r11, Operation[].class);
        goto L6
    }

    public static String apply(String r3, String r4) {
        return JSON.toJSONString(apply(JSON.parse(r3, new Feature[]{Feature.OrderedField}), r4));
    }

    private static boolean isObject(String r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        int r1 = 0;
    L7:
        if (r1 >= r4.length()) goto L18;
        char r2 = r4.charAt(r1);
        if (JSONLexerBase.isWhitespace(r2) == false) goto L12;
        r1 = r1 + 1;
        goto L7
    L12:
        if (r2 != '{') goto L17;
        return true;
    L17:
        return false;
    L18:
        return false;
    }
}
