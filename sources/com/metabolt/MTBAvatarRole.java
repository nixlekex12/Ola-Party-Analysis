package com.metabolt;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface MTBAvatarRole {

    public static final enum FaceShape extends Enum<FaceShape> {
        private static final /* synthetic */ FaceShape[] $VALUES = null;
        public static final FaceShape Brow_Inner_High = null;
        public static final FaceShape Brow_Mid_High = null;
        public static final FaceShape Brow_Move_High = null;
        public static final FaceShape Brow_Move_Width = null;
        public static final FaceShape Brow_Outter_High = null;
        public static final FaceShape Cheek_CheekMuscle_Width = null;
        public static final FaceShape Cheek_CheekSize_Width = null;
        public static final FaceShape Cheek_CheekWidth_Width = null;
        public static final FaceShape Cheek_ChinSide_High = null;
        public static final FaceShape Cheek_ChinSide_Width = null;
        public static final FaceShape Cheek_Chin_High = null;
        public static final FaceShape Cheek_Chin_Width_FrontView = null;
        public static final FaceShape Cheek_Chin_Width_SideView = null;
        public static final FaceShape Cheek_Jaw_High = null;
        public static final FaceShape Cheek_Jaw_Width = null;
        public static final FaceShape Eyes_CorInner_High = null;
        public static final FaceShape Eyes_CorInner_Width = null;
        public static final FaceShape Eyes_CorOutter_High = null;
        public static final FaceShape Eyes_CorOutter_Width = null;
        public static final FaceShape Eyes_LipLower_High = null;
        public static final FaceShape Eyes_LipLower_Width = null;
        public static final FaceShape Eyes_LipUpperIn_High = null;
        public static final FaceShape Eyes_LipUpperOut_High = null;
        public static final FaceShape Eyes_LipUpper_High = null;
        public static final FaceShape Eyes_LipUpper_Width = null;
        public static final FaceShape Eyes_Move_High = null;
        public static final FaceShape Eyes_Move_Width_FrontView = null;
        public static final FaceShape Eyes_Move_Width_SideView = null;
        public static final FaceShape Eyes_Overall_Rotate = null;
        public static final FaceShape Eyes_Pupil_Size = null;
        public static final FaceShape Eyes_Size_High = null;
        public static final FaceShape Eyes_Size_Width = null;
        public static final FaceShape Mouth_Cor_High = null;
        public static final FaceShape Mouth_LipLower_High = null;
        public static final FaceShape Mouth_LipLower_Width = null;
        public static final FaceShape Mouth_LipUpper_High = null;
        public static final FaceShape Mouth_LipUpper_Width = null;
        public static final FaceShape Mouth_Move_High = null;
        public static final FaceShape Mouth_Move_Width_FrontView = null;
        public static final FaceShape Mouth_Move_Width_SideView = null;
        public static final FaceShape Mouth_Tip_High = null;
        public static final FaceShape Mouth_Tip_Width = null;
        public static final FaceShape Nose_Move_High = null;
        public static final FaceShape Nose_Move_Width_FrontView = null;
        public static final FaceShape Nose_Move_Width_SideView = null;
        public static final FaceShape Nose_Side_High = null;
        public static final FaceShape Nose_Side_Width = null;
        public static final FaceShape Nose_Tip_High = null;
        public static final FaceShape Nose_Tip_Width_FrontView = null;
        public static final FaceShape Nose_Tip_Width_SideView = null;
        private int value;

        static {
            FaceShape r0 = new FaceShape("Eyes_Move_High", 0, 0);
            Eyes_Move_High = r0;
            FaceShape r1 = new FaceShape("Eyes_Move_Width_FrontView", 1, 1);
            Eyes_Move_Width_FrontView = r1;
            FaceShape r3 = new FaceShape("Eyes_Move_Width_SideView", 2, 2);
            Eyes_Move_Width_SideView = r3;
            FaceShape r5 = new FaceShape("Eyes_Size_High", 3, 3);
            Eyes_Size_High = r5;
            FaceShape r7 = new FaceShape("Eyes_Size_Width", 4, 4);
            Eyes_Size_Width = r7;
            FaceShape r9 = new FaceShape("Eyes_Overall_Rotate", 5, 5);
            Eyes_Overall_Rotate = r9;
            FaceShape r11 = new FaceShape("Eyes_Pupil_Size", 6, 6);
            Eyes_Pupil_Size = r11;
            FaceShape r13 = new FaceShape("Eyes_LipUpper_High", 7, 7);
            Eyes_LipUpper_High = r13;
            FaceShape r15 = new FaceShape("Eyes_LipUpper_Width", 8, 8);
            Eyes_LipUpper_Width = r15;
            FaceShape r14 = new FaceShape("Eyes_LipUpperIn_High", 9, 9);
            Eyes_LipUpperIn_High = r14;
            FaceShape r12 = new FaceShape("Eyes_LipUpperOut_High", 10, 10);
            Eyes_LipUpperOut_High = r12;
            FaceShape r10 = new FaceShape("Eyes_CorInner_High", 11, 11);
            Eyes_CorInner_High = r10;
            FaceShape r8 = new FaceShape("Eyes_CorInner_Width", 12, 12);
            Eyes_CorInner_Width = r8;
            FaceShape r6 = new FaceShape("Eyes_CorOutter_High", 13, 13);
            Eyes_CorOutter_High = r6;
            FaceShape r4 = new FaceShape("Eyes_CorOutter_Width", 14, 14);
            Eyes_CorOutter_Width = r4;
            FaceShape r2 = new FaceShape("Eyes_LipLower_High", 15, 15);
            Eyes_LipLower_High = r2;
            FaceShape r16 = new FaceShape("Eyes_LipLower_Width", 16, 16);
            Eyes_LipLower_Width = r16;
            FaceShape r17 = new FaceShape("Cheek_Chin_High", 17, 17);
            Cheek_Chin_High = r17;
            FaceShape r18 = new FaceShape("Cheek_Chin_Width_FrontView", 18, 18);
            Cheek_Chin_Width_FrontView = r18;
            FaceShape r19 = new FaceShape("Cheek_Chin_Width_SideView", 19, 19);
            Cheek_Chin_Width_SideView = r19;
            FaceShape r20 = new FaceShape("Cheek_ChinSide_High", 20, 20);
            Cheek_ChinSide_High = r20;
            FaceShape r21 = new FaceShape("Cheek_ChinSide_Width", 21, 21);
            Cheek_ChinSide_Width = r21;
            FaceShape r22 = new FaceShape("Cheek_Jaw_High", 22, 22);
            Cheek_Jaw_High = r22;
            FaceShape r23 = new FaceShape("Cheek_Jaw_Width", 23, 23);
            Cheek_Jaw_Width = r23;
            FaceShape r24 = new FaceShape("Cheek_CheekSize_Width", 24, 24);
            Cheek_CheekSize_Width = r24;
            FaceShape r25 = new FaceShape("Cheek_CheekWidth_Width", 25, 25);
            Cheek_CheekWidth_Width = r25;
            FaceShape r26 = new FaceShape("Cheek_CheekMuscle_Width", 26, 26);
            Cheek_CheekMuscle_Width = r26;
            FaceShape r27 = new FaceShape("Nose_Move_High", 27, 27);
            Nose_Move_High = r27;
            FaceShape r28 = new FaceShape("Nose_Move_Width_FrontView", 28, 28);
            Nose_Move_Width_FrontView = r28;
            FaceShape r29 = new FaceShape("Nose_Move_Width_SideView", 29, 29);
            Nose_Move_Width_SideView = r29;
            FaceShape r30 = new FaceShape("Nose_Tip_High", 30, 30);
            Nose_Tip_High = r30;
            FaceShape r31 = new FaceShape("Nose_Tip_Width_FrontView", 31, 31);
            Nose_Tip_Width_FrontView = r31;
            FaceShape r32 = new FaceShape("Nose_Tip_Width_SideView", 32, 32);
            Nose_Tip_Width_SideView = r32;
            FaceShape r33 = new FaceShape("Nose_Side_High", 33, 33);
            Nose_Side_High = r33;
            FaceShape r34 = new FaceShape("Nose_Side_Width", 34, 34);
            Nose_Side_Width = r34;
            FaceShape r35 = new FaceShape("Mouth_Move_High", 35, 35);
            Mouth_Move_High = r35;
            FaceShape r36 = new FaceShape("Mouth_Move_Width_FrontView", 36, 36);
            Mouth_Move_Width_FrontView = r36;
            FaceShape r37 = new FaceShape("Mouth_Move_Width_SideView", 37, 37);
            Mouth_Move_Width_SideView = r37;
            FaceShape r38 = new FaceShape("Mouth_Cor_High", 38, 38);
            Mouth_Cor_High = r38;
            FaceShape r39 = new FaceShape("Mouth_Tip_High", 39, 39);
            Mouth_Tip_High = r39;
            FaceShape r40 = new FaceShape("Mouth_Tip_Width", 40, 40);
            Mouth_Tip_Width = r40;
            FaceShape r41 = new FaceShape("Mouth_LipUpper_High", 41, 41);
            Mouth_LipUpper_High = r41;
            FaceShape r42 = new FaceShape("Mouth_LipUpper_Width", 42, 42);
            Mouth_LipUpper_Width = r42;
            FaceShape r43 = new FaceShape("Mouth_LipLower_High", 43, 43);
            Mouth_LipLower_High = r43;
            FaceShape r44 = new FaceShape("Mouth_LipLower_Width", 44, 44);
            Mouth_LipLower_Width = r44;
            FaceShape r45 = new FaceShape("Brow_Move_High", 45, 45);
            Brow_Move_High = r45;
            FaceShape r46 = new FaceShape("Brow_Move_Width", 46, 46);
            Brow_Move_Width = r46;
            FaceShape r47 = new FaceShape("Brow_Inner_High", 47, 47);
            Brow_Inner_High = r47;
            FaceShape r48 = new FaceShape("Brow_Mid_High", 48, 48);
            Brow_Mid_High = r48;
            FaceShape r49 = new FaceShape("Brow_Outter_High", 49, 49);
            Brow_Outter_High = r49;
            $VALUES = new FaceShape[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49};
        }

        private FaceShape(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static FaceShape valueOf(String r1) {
            return (FaceShape) Enum.valueOf(FaceShape.class, r1);
        }

        public static FaceShape[] values() {
            return (FaceShape[]) $VALUES.clone();
        }
    }

    Map<FaceShape, Float> getAllFaceShape();

    String getUid();

    int resetFaceEmotion();

    int resetMusicBeat();

    int resetMusicDance();

    int setAvatarViewType(int r1);

    int setDanceRange(float r1);

    int setFaceEmotion(MTBFaceEmotion r1);

    int setFaceShape(FaceShape r1, float r2);

    int setFaceShapeInfo(MTBFaceShapeInfo r1);

    int setMusicBeat(MTBMusicBeatInfo r1);

    int setMusicBeatAnimation(String r1);

    int setMusicDance(MTBMusicDanceInfo r1);

    int setMusicDanceFile(String r1);

    int updateModel(String r1);
}
