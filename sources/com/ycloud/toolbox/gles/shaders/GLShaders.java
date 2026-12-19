package com.ycloud.toolbox.gles.shaders;

/* JADX INFO: loaded from: classes5.dex */
public class GLShaders {

    public static final enum AttributeType extends Enum<AttributeType> {
        private static final /* synthetic */ AttributeType[] $VALUES = null;
        public static final AttributeType ATTRIBUTE_POSITION = null;
        public static final AttributeType ATTRIBUTE_TEXTURECOORDINATE = null;
        private final int value;

        static {
            AttributeType r0 = new AttributeType("ATTRIBUTE_POSITION", 0, 0);
            ATTRIBUTE_POSITION = r0;
            AttributeType r1 = new AttributeType("ATTRIBUTE_TEXTURECOORDINATE", 1, 1);
            ATTRIBUTE_TEXTURECOORDINATE = r1;
            $VALUES = new AttributeType[]{r0, r1};
        }

        private AttributeType(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static AttributeType valueOf(String r1) {
            return (AttributeType) Enum.valueOf(AttributeType.class, r1);
        }

        public static AttributeType[] values() {
            return (AttributeType[]) $VALUES.clone();
        }

        public int getValue() {
            return this.value;
        }
    }

    static {
    }

    public static String a(String r3) {
        return "#extension GL_OES_EGL_image_external : require\n" + new String(r3).replace("uniform sampler2D uInputImageTexture;", "uniform samplerExternalOES uInputImageTexture;");
    }
}
