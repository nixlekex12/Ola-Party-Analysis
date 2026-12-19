package com.venus;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AvatarFeatureMapping {

    public static class HagoFaceAttribute {

        public static class Beard {
            public Beard() {
            }
        }

        public static class FemaleHair {
            public FemaleHair() {
            }
        }

        public static class Gender {
            public Gender() {
            }
        }

        public static class Glass {
            public Glass() {
            }
        }

        public static class Headcraft {
            public Headcraft() {
            }
        }

        public static class MaleHair {
            public MaleHair() {
            }
        }

        public HagoFaceAttribute() {
        }
    }

    public static class HagoFaceShapeBS {
        public HagoFaceShapeBS() {
        }
    }

    public AvatarFeatureMapping() {
    }

    public static Map convertToHagoAvatar(Venus.VN_AvatarData r3) {
        HashMap r0 = new HashMap();
        Map r1 = convertToHagoFaceShape(r3);
        Map r4 = convertToHagoFaceAttribute(r3);
        r0.put("faceShape", r1);
        r0.put("faceAttribute", r4);
        return r0;
    }

    private static Map convertToHagoFaceAttribute(Venus.VN_AvatarData r16) {
        HashMap r1 = new HashMap();
        if (r16.gender != 0) goto L5;
        String r2 = "male";
    L6:
        r1.put("gender", r2);
        if (r16.glass != 1) goto L9;
        r1.put("glass", "exist");
    L11:
        if (r16.gender != 0) goto L64;
        Venus.VN_AvatarBeardInfo r3 = r16.beardInfo;
        if (r3.leftAndRight != 1) goto L17;
        String r4 = "all";
    L15:
        r1.put("beard", r4);
    L24:
        if (r16.headCraft == 1) goto L65;
        HashMap r5 = new HashMap();
        Venus.VN_AvatarHairInfo r0 = r16.hairInfo;
        int r6 = r0.length;
        if (r6 != 5) goto L29;
    L61:
        r5.put("hair_length", "malehair_length_buzzcut");
    L62:
        r5.put("hair_bang", "malehair_bang_none");
    L125:
        r1.put("hair", r5);
    L126:
        return r1;
    L29:
        if (r6 == 6) goto L61;
        if (r6 != 3) goto L34;
    L37:
        int r10 = r0.bang;
        if (r10 == 0) goto L59;
        if (r10 == 5) goto L59;
        if (r10 != 1) goto L43;
    L36:
        r5.put("hair_length", "malehair_length_middle_long");
        r5.put("hair_bang", "malehair_bang_side");
        goto L125
    L43:
        if (r10 == 2) goto L36;
        if (r10 == 8) goto L36;
        if (r10 != 9) goto L51;
    L49:
        r5.put("hair_length", "malehair_length_short");
        goto L62
    L51:
        if (r10 != 4) goto L36;
        if (r0.shortStraightHair != 0) goto L49;
        if (r6 != 3) goto L57;
        r5.put("hair_length", "malehair_length_middle_long");
    L58:
        String r7 = "malehair_bang_back";
    L60:
        r5.put("hair_bang", r7);
        goto L125
    L57:
        r5.put("hair_length", "malehair_length_short");
    L59:
        r5.put("hair_length", "malehair_length_middle_long");
        r7 = "malehair_bang_neat";
        goto L60
    L34:
        if (r6 != 4) goto L36;
    L65:
        r1.put("headcraft", "exist");
        goto L126
    L17:
        if (r3.top != 1) goto L19;
    L22:
        r4 = "up_down";
        goto L15
    L19:
        if (r3.bottom == 1) goto L22;
        r1.put("beard", "none");
        goto L24
    L64:
        if (r16.headCraft == 1) goto L65;
        r5 = new HashMap();
        Venus.VN_AvatarHairInfo r8 = r16.hairInfo;
        int r9 = r8.length;
        if (r9 != 1) goto L84;
        int r11 = r8.bang;
        if (r11 == 0) goto L78;
        if (r11 == 5) goto L78;
        if (r11 == 9) goto L78;
        if (r8.ponyTail != 1) goto L124;
    L75:
        r5.put("hair_length", "femalehair_length_long");
    L76:
        r5.put("hair_bang", "femalehair_bang_none");
    L81:
        r5.put("hair_ponytail", "femalehair_ponytail_none");
    L124:
        r5.put("hair_length", "femalehair_length_middle_long");
        r5.put("hair_bang", "femalehair_bang_none");
    L83:
        r5.put("hair_ponytail", "femalehair_ponytail_exist");
    L78:
        if (r8.ponyTail != 1) goto L82;
        r5.put("hair_length", "femalehair_length_long");
    L80:
        r5.put("hair_bang", "femalehair_bang_neat");
    L82:
        r5.put("hair_length", "femalehair_length_middle_long");
        r5.put("hair_bang", "femalehair_bang_neat");
        goto L83
    L84:
        if (r9 != 0) goto L97;
        int r12 = r8.bang;
        if (r12 == 0) goto L94;
        if (r12 == 5) goto L94;
        if (r12 == 9) goto L94;
        if (r8.ponyTail != 1) goto L124;
    L94:
        if (r8.ponyTail != 1) goto L82;
        r5.put("hair_length", "femalehair_length_middle_long");
        goto L80
    L97:
        if (r9 != 2) goto L109;
        int r13 = r8.bang;
        if (r13 == 0) goto L107;
        if (r13 == 5) goto L107;
        if (r13 == 9) goto L107;
        if (r8.ponyTail != 1) goto L124;
    L105:
        r5.put("hair_length", "femalehair_length_short");
    L107:
        if (r8.ponyTail != 1) goto L82;
    L108:
        r5.put("hair_length", "femalehair_length_short");
        goto L80
    L109:
        if (r9 == 5) goto L124;
        if (r9 == 6) goto L124;
        int r14 = r8.bang;
        if (r14 == 0) goto L122;
        if (r14 == 5) goto L122;
        if (r14 == 9) goto L122;
        if (r8.ponyTail != 1) goto L124;
    L122:
        if (r8.ponyTail != 1) goto L82;
    L9:
        r1.put("glass", "none");
        goto L11
    L5:
        r2 = "female";
        goto L6
    }

    private static Map convertToHagoFaceShape(Venus.VN_AvatarData r14) {
        HashMap r0 = new HashMap();
        r0.put("NoseTip_Back", 50);
        float r1 = Math.min(Math.max(r14.faceShapes[19], 0.493f), 0.6f);
        if (r1 <= 0.506f) goto L5;
        float r2 = (((r1 - 0.506f) * 10.638293f) * 50.0f) + 50.0f;
    L6:
        r0.put("Jaw_Wide", Float.valueOf(r2));
        r0.put("Chin_Flat", Float.valueOf(r2));
        r0.put("Jaw_Down", Float.valueOf(r2));
        r0.put("ChinSide_Wide", Float.valueOf(r2));
        r0.put("ChinSide_Down", Float.valueOf(r2));
        float r3 = r14.faceShapes[20];
        if (r3 <= 0.5f) goto L9;
        Float r4 = Float.valueOf(((r3 - 0.5f) * 2.0f) * 60.0f);
        String r5 = "Chin_Down";
    L10:
        r0.put(r5, r4);
        float r6 = r14.faceShapes[21];
        if (r6 <= 0.5f) goto L13;
        Float r7 = Float.valueOf(((r6 - 0.5f) * 2.0f) * 100.0f);
        String r8 = "CheekSize_Wide";
    L14:
        r0.put(r8, r7);
        float r9 = r14.faceShapes[13];
        if (r9 <= 0.5f) goto L17;
        Float r10 = Float.valueOf(((r9 - 0.5f) * 2.0f) * 80.0f);
        String r11 = "MouthMove_Wide";
    L18:
        r0.put(r11, r10);
        float r12 = r14.faceShapes[12];
        if (r12 <= 0.5f) goto L21;
        Float r13 = Float.valueOf(((r12 - 0.5f) * 2.0f) * 100.0f);
        String r15 = "MouthMove_Down";
    L22:
        r0.put(r15, r13);
        float r16 = r14.faceShapes[16];
        if (r16 <= 0.5f) goto L25;
        Float r17 = Float.valueOf(Math.min(((r16 - 0.5f) * 2.0f) * 100.0f, 30.0f));
        String r18 = "MouthCor_Up";
    L26:
        r0.put(r18, r17);
        float r19 = r14.faceShapes[14];
        if (r19 <= 0.5f) goto L29;
        Float r20 = Float.valueOf(Math.min(((r19 - 0.5f) * 2.0f) * 100.0f, 100.0f));
        String r21 = "LipUpper_Wide";
    L30:
        r0.put(r21, r20);
        float r22 = r14.faceShapes[15];
        if (r22 <= 0.5f) goto L33;
        Float r23 = Float.valueOf(Math.min(((r22 - 0.5f) * 2.0f) * 100.0f, 50.0f));
        String r24 = "LipLower_Wide";
    L34:
        r0.put(r24, r23);
        float r25 = Math.min(Math.max(r14.faceShapes[8], 0.2f), 0.8f);
        if (r25 <= 0.5f) goto L37;
        Float r26 = Float.valueOf(((r25 - 0.5f) * 2.1666665f) * 100.0f);
        String r27 = "NoseMove_Wide";
    L38:
        r0.put(r27, r26);
        float r28 = Math.min(Math.max(r14.faceShapes[9], 0.484f), 0.717f);
        if (r28 <= 0.573f) goto L41;
        Float r29 = Float.valueOf(((r28 - 0.573f) * 4.861111f) * 100.0f);
        String r30 = "NoseMove_Down";
    L42:
        r0.put(r30, r29);
        float r31 = r14.faceShapes[4];
        if (r31 <= 0.5f) goto L45;
        float r32 = (r31 - 0.5f) * 2.0f;
        r0.put("EyesSize_Mini", Float.valueOf(50.0f - (r32 * 50.0f)));
        float r110 = 25.0f - (r32 * 25.0f);
        r0.put("EyesSize_Squint", Float.valueOf(r110));
        Float r33 = Float.valueOf(r110);
    L46:
        r0.put("Pupil_Mini", r33);
        float r34 = Math.min(Math.max(r14.faceShapes[5], 0.2f), 0.478f);
        if (r34 <= 0.317f) goto L49;
        Float r35 = Float.valueOf((((r34 - 0.317f) * 6.2111807f) * 100.0f) * 0.45f);
        String r36 = "EyesMove_Up";
    L50:
        r0.put(r36, r35);
        float r37 = Math.min(Math.max(r14.faceShapes[7], 0.2f), 0.8f);
        if (r37 <= 0.469f) goto L53;
        float r38 = (r37 - 0.469f) * 3.021148f;
        r0.put("EyesMove_In", Float.valueOf(50.0f - (r38 * 50.0f)));
        Float r39 = Float.valueOf((r38 * 30.0f) + 30.0f);
    L54:
        r0.put("BrowMove_Wide", r39);
        float r40 = Math.min(Math.max(r14.faceShapes[2], 0.2f), 0.8f);
        if (r40 <= 0.43f) goto L57;
        Float r41 = Float.valueOf(((r40 - 0.43f) * 2.7027028f) * 100.0f);
        String r42 = "BrowMove_Up";
    L58:
        r0.put(r42, r41);
        float r111 = r14.faceShapes[3];
        if (r111 <= 0.5f) goto L61;
        float r112 = r111 - 0.5f;
        float r43 = Math.min((7.0f * r112) * 100.0f, 65.0f);
        float r113 = Math.min((r112 * 4.0f) * 100.0f, 65.0f);
        r0.put("BrowOutter_Down", Float.valueOf(r43));
        Float r114 = Float.valueOf(r113);
        String r44 = "BrowInner_Up";
    L62:
        r0.put(r44, r114);
        return r0;
    L61:
        float r115 = Math.min((0.5f - r111) * 100.0f, 65.0f);
        r0.put("BrowOutter_Up", Float.valueOf(r115));
        r114 = Float.valueOf(r115);
        r44 = "BrowInner_Down";
        goto L62
    L57:
        r41 = Float.valueOf(((0.43f - r40) * 4.347826f) * 100.0f);
        r42 = "BrowMove_Down";
        goto L58
    L53:
        float r45 = (0.469f - r37) * 3.7174723f;
        r0.put("EyesMove_In", Float.valueOf((r45 * 50.0f) + 50.0f));
        r39 = Float.valueOf(30.0f - (r45 * 30.0f));
        goto L54
    L49:
        r35 = Float.valueOf((((0.317f - r34) * 8.5470085f) * 100.0f) * 0.2f);
        r36 = "EyesMove_Down";
        goto L50
    L45:
        float r46 = (0.5f - r31) * 2.0f;
        r0.put("EyesSize_Mini", Float.valueOf((r46 * 50.0f) + 50.0f));
        float r47 = (r46 * 25.0f) + 25.0f;
        r0.put("EyesSize_Squint", Float.valueOf(r47));
        r33 = Float.valueOf(r47);
        goto L46
    L41:
        r29 = Float.valueOf(((0.573f - r28) * 5.6179767f) * 100.0f);
        r30 = "NoseMove_Up";
        goto L42
    L37:
        r26 = Float.valueOf(((0.5f - r25) * 2.1666665f) * 100.0f);
        r27 = "NoseMove_Narrow";
        goto L38
    L33:
        r23 = Float.valueOf(Math.min(((0.5f - r22) * 2.0f) * 100.0f, 20.0f));
        r24 = "LipLower_Narrow";
        goto L34
    L29:
        r20 = Float.valueOf(Math.min(((0.5f - r19) * 2.0f) * 100.0f, 20.0f));
        r21 = "LipUpper_Narrow";
        goto L30
    L25:
        r17 = Float.valueOf(Math.min(((0.5f - r16) * 2.0f) * 100.0f, 50.0f));
        r18 = "MouthCor_Down";
        goto L26
    L21:
        r13 = Float.valueOf(((0.5f - r12) * 2.0f) * 100.0f);
        r15 = "MouthMove_Up";
        goto L22
    L17:
        r10 = Float.valueOf(((0.5f - r9) * 2.0f) * 80.0f);
        r11 = "MouthMove_Narrow";
        goto L18
    L13:
        r7 = Float.valueOf(((0.5f - r6) * 2.0f) * 20.0f);
        r8 = "CheekSize_Narrow";
        goto L14
    L9:
        r4 = Float.valueOf(((0.5f - r3) * 2.0f) * 60.0f);
        r5 = "Chin_Up";
        goto L10
    L5:
        r2 = 50.0f - (((0.506f - r1) * 76.92319f) * 50.0f);
        goto L6
    }
}
