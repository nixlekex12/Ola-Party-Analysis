package com.yy.weight.bubble;

import android.util.SparseArray;
import android.view.View;

/* JADX INFO: loaded from: classes10.dex */
public interface BubbleStyle {

    public static final enum ArrowDirection extends Enum<ArrowDirection> {
        private static final /* synthetic */ ArrowDirection[] $VALUES = null;
        public static final ArrowDirection Auto = null;
        public static final ArrowDirection Down = null;
        public static final ArrowDirection Left = null;
        public static final ArrowDirection None = null;
        public static final ArrowDirection Right = null;
        public static final ArrowDirection Up = null;
        private static final SparseArray<ArrowDirection> intToTypeDict = null;
        private int mValue;

        static {
            int r2 = 0;
            ArrowDirection r0 = new ArrowDirection("None", 0, -1);
            None = r0;
            ArrowDirection r1 = new ArrowDirection("Auto", 1, 0);
            Auto = r1;
            ArrowDirection r3 = new ArrowDirection("Left", 2, 1);
            Left = r3;
            ArrowDirection r5 = new ArrowDirection("Up", 3, 2);
            Up = r5;
            ArrowDirection r7 = new ArrowDirection("Right", 4, 3);
            Right = r7;
            ArrowDirection r9 = new ArrowDirection("Down", 5, 4);
            Down = r9;
            $VALUES = new ArrowDirection[]{r0, r1, r3, r5, r7, r9};
            intToTypeDict = new SparseArray();
            ArrowDirection[] r4 = values();
            int r6 = r4.length;
        L3:
            if (r2 >= r6) goto L5;
            ArrowDirection r8 = r4[r2];
            intToTypeDict.put(r8.mValue, r8);
            r2 = r2 + 1;
            goto L3
        }

        private ArrowDirection(String r1, int r2, int r3) {
            super(r1, r2);
            this.mValue = r3;
        }

        public static ArrowDirection valueOf(int r1) {
            ArrowDirection r2 = intToTypeDict.get(r1);
            if (r2 == null) goto L5;
            return r2;
        L5:
            return Auto;
        }

        public static ArrowDirection valueOf(String r1) {
            return (ArrowDirection) Enum.valueOf(ArrowDirection.class, r1);
        }

        public static ArrowDirection[] values() {
            return (ArrowDirection[]) $VALUES.clone();
        }

        public int getValue() {
            return this.mValue;
        }

        public boolean isDown() {
            if (this != Down) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean isLeft() {
            if (this != Left) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean isRight() {
            if (this != Right) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean isUp() {
            if (this != Up) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public static final enum ArrowPosPolicy extends Enum<ArrowPosPolicy> {
        private static final /* synthetic */ ArrowPosPolicy[] $VALUES = null;
        public static final ArrowPosPolicy SelfBegin = null;
        public static final ArrowPosPolicy SelfCenter = null;
        public static final ArrowPosPolicy SelfEnd = null;
        public static final ArrowPosPolicy TargetCenter = null;
        private static final SparseArray<ArrowPosPolicy> intToTypeDict = null;
        private int mValue;

        static {
            int r2 = 0;
            ArrowPosPolicy r0 = new ArrowPosPolicy("TargetCenter", 0, 0);
            TargetCenter = r0;
            ArrowPosPolicy r1 = new ArrowPosPolicy("SelfCenter", 1, 1);
            SelfCenter = r1;
            ArrowPosPolicy r3 = new ArrowPosPolicy("SelfBegin", 2, 2);
            SelfBegin = r3;
            ArrowPosPolicy r5 = new ArrowPosPolicy("SelfEnd", 3, 3);
            SelfEnd = r5;
            $VALUES = new ArrowPosPolicy[]{r0, r1, r3, r5};
            intToTypeDict = new SparseArray();
            ArrowPosPolicy[] r4 = values();
            int r6 = r4.length;
        L3:
            if (r2 >= r6) goto L5;
            ArrowPosPolicy r7 = r4[r2];
            intToTypeDict.put(r7.mValue, r7);
            r2 = r2 + 1;
            goto L3
        }

        private ArrowPosPolicy(String r1, int r2, int r3) {
            super(r1, r2);
            this.mValue = r3;
        }

        public static ArrowPosPolicy valueOf(int r1) {
            ArrowPosPolicy r2 = intToTypeDict.get(r1);
            if (r2 == null) goto L5;
            return r2;
        L5:
            return TargetCenter;
        }

        public static ArrowPosPolicy valueOf(String r1) {
            return (ArrowPosPolicy) Enum.valueOf(ArrowPosPolicy.class, r1);
        }

        public static ArrowPosPolicy[] values() {
            return (ArrowPosPolicy[]) $VALUES.clone();
        }

        public int getValue() {
            return this.mValue;
        }
    }

    void setArrowDirection(ArrowDirection r1);

    void setArrowPosDelta(float r1);

    void setArrowPosPolicy(ArrowPosPolicy r1);

    void setArrowTo(View r1);

    void setCornerRadius(float r1);

    void setFillColor(int r1);

    void setPadding(int r1, int r2, int r3, int r4);
}
