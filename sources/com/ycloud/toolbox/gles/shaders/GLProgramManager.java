package com.ycloud.toolbox.gles.shaders;

import com.ycloud.toolbox.gles.utils.g;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class GLProgramManager {
    private HashMap<ProgramType, g> a;

    public static final enum ProgramType extends Enum<ProgramType> {
        private static final /* synthetic */ ProgramType[] $VALUES = null;
        public static final ProgramType CLIP_TEXTURE_FRAGMENT_EXT_PROGRAM = null;
        public static final ProgramType CLIP_TEXTURE_FRAGMENT_PROGRAM = null;
        public static final ProgramType FADE_BLEND_PROGRAM = null;
        public static final ProgramType MVP_TEXTURE_EXT_PROGRAM = null;
        public static final ProgramType MVP_TEXTURE_PROGRAM = null;
        public static final ProgramType NV12_PROGRAM = null;
        public static final ProgramType ORIGIN_TEXTURE_EXT_PROGRAM = null;
        public static final ProgramType ORIGIN_TEXTURE_PROGRAM = null;
        public static final ProgramType YUV_PROGRAM = null;

        static {
            ProgramType r0 = new ProgramType("ORIGIN_TEXTURE_PROGRAM", 0);
            ORIGIN_TEXTURE_PROGRAM = r0;
            ProgramType r1 = new ProgramType("ORIGIN_TEXTURE_EXT_PROGRAM", 1);
            ORIGIN_TEXTURE_EXT_PROGRAM = r1;
            ProgramType r3 = new ProgramType("YUV_PROGRAM", 2);
            YUV_PROGRAM = r3;
            ProgramType r5 = new ProgramType("NV12_PROGRAM", 3);
            NV12_PROGRAM = r5;
            ProgramType r7 = new ProgramType("MVP_TEXTURE_PROGRAM", 4);
            MVP_TEXTURE_PROGRAM = r7;
            ProgramType r9 = new ProgramType("MVP_TEXTURE_EXT_PROGRAM", 5);
            MVP_TEXTURE_EXT_PROGRAM = r9;
            ProgramType r11 = new ProgramType("FADE_BLEND_PROGRAM", 6);
            FADE_BLEND_PROGRAM = r11;
            ProgramType r13 = new ProgramType("CLIP_TEXTURE_FRAGMENT_PROGRAM", 7);
            CLIP_TEXTURE_FRAGMENT_PROGRAM = r13;
            ProgramType r15 = new ProgramType("CLIP_TEXTURE_FRAGMENT_EXT_PROGRAM", 8);
            CLIP_TEXTURE_FRAGMENT_EXT_PROGRAM = r15;
            $VALUES = new ProgramType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        }

        private ProgramType(String r1, int r2) {
            super(r1, r2);
        }

        public static ProgramType valueOf(String r1) {
            return (ProgramType) Enum.valueOf(ProgramType.class, r1);
        }

        public static ProgramType[] values() {
            return (ProgramType[]) $VALUES.clone();
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ProgramType.values().length];
            a = r0;
            r0[ProgramType.ORIGIN_TEXTURE_PROGRAM.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L24:
            a[ProgramType.ORIGIN_TEXTURE_EXT_PROGRAM.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L28:
            a[ProgramType.YUV_PROGRAM.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L38:
            a[ProgramType.NV12_PROGRAM.ordinal()] = 4;     // Catch: NoSuchFieldError -> L16
        L26:
            a[ProgramType.MVP_TEXTURE_PROGRAM.ordinal()] = 5;     // Catch: NoSuchFieldError -> L17
        L30:
            a[ProgramType.MVP_TEXTURE_EXT_PROGRAM.ordinal()] = 6;     // Catch: NoSuchFieldError -> L18
        L32:
            a[ProgramType.FADE_BLEND_PROGRAM.ordinal()] = 7;     // Catch: NoSuchFieldError -> L19
        L34:
            a[ProgramType.CLIP_TEXTURE_FRAGMENT_PROGRAM.ordinal()] = 8;     // Catch: NoSuchFieldError -> L20
        L22:
            a[ProgramType.CLIP_TEXTURE_FRAGMENT_EXT_PROGRAM.ordinal()] = 9;     // Catch: NoSuchFieldError -> L21
            return;
        }
    }

    static {
    }

    public GLProgramManager() {
        this.a = new HashMap();
    }

    private void a(g r3, ProgramType r4) {
        r3.a("aPosition", 0);
        r3.a("aTextureCoordinate", 1);
        this.a.put(r4, r3);
    }

    private g d(ProgramType r8) {
        g r0 = new g();
        switch(a.a[r8.ordinal()]) {
            case 1: goto L30;
            case 2: goto L27;
            case 3: goto L24;
            case 4: goto L21;
            case 5: goto L18;
            case 6: goto L15;
            case 7: goto L12;
            case 8: goto L9;
            case 9: goto L6;
            default: goto L32;
        };
    L32:
        return r0;
    L6:
        if (r0.b("precision mediump float;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoordinate;\nvarying vec2 vTextureCoordinate;\nuniform mat4 uModelViewProjMatrix;\nuniform mat4 uTextureMatrix;\nvoid main() {\n    gl_Position = uModelViewProjMatrix * aPosition;\n    vTextureCoordinate = (uTextureMatrix * aTextureCoordinate).xy;\n}", GLShaders.a("precision highp float;\n\nvarying vec2 vTextureCoordinate;\n\nuniform sampler2D uInputImageTexture;\n\nuniform float uClipBottom;\nuniform float uClipTop;\nuniform float uClipLeft;\nuniform float uClipRight;\n\n\nvoid main(void)\n{\n    vec2 pos = vec2(uClipLeft + vTextureCoordinate.x * (uClipRight - uClipLeft), uClipBottom + vTextureCoordinate.y * (uClipTop - uClipBottom));\n    gl_FragColor = vec4(texture2D(uInputImageTexture, pos));\n}\n")) == false) goto L32;
    L31:
        a(r0, r8);
        goto L32
    L9:
        if (r0.b("precision mediump float;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoordinate;\nvarying vec2 vTextureCoordinate;\nuniform mat4 uModelViewProjMatrix;\nuniform mat4 uTextureMatrix;\nvoid main() {\n    gl_Position = uModelViewProjMatrix * aPosition;\n    vTextureCoordinate = (uTextureMatrix * aTextureCoordinate).xy;\n}", "precision highp float;\n\nvarying vec2 vTextureCoordinate;\n\nuniform sampler2D uInputImageTexture;\n\nuniform float uClipBottom;\nuniform float uClipTop;\nuniform float uClipLeft;\nuniform float uClipRight;\n\n\nvoid main(void)\n{\n    vec2 pos = vec2(uClipLeft + vTextureCoordinate.x * (uClipRight - uClipLeft), uClipBottom + vTextureCoordinate.y * (uClipTop - uClipBottom));\n    gl_FragColor = vec4(texture2D(uInputImageTexture, pos));\n}\n") == false) goto L32;
    L12:
        if (r0.b("attribute vec4 aPosition;\nattribute vec4 aTextureCoordinate;\nvarying vec2 vTextureCoordinate;\nuniform mat4 uTextureMatrix;\nvoid main() {\n   gl_Position = aPosition;\n   vTextureCoordinate = (uTextureMatrix * aTextureCoordinate).xy;\n}\n", "precision mediump float; \nvarying mediump vec2 vTextureCoordinate; \nuniform float uTweenFactor; \nuniform sampler2D uInputImageTexture; \nuniform sampler2D uInputImageTexture2; \nvoid main() {\n   gl_FragColor = mix(texture2D(uInputImageTexture, vTextureCoordinate), texture2D(uInputImageTexture2, vTextureCoordinate), uTweenFactor);\n}\n") == false) goto L32;
    L15:
        if (r0.b("precision mediump float;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoordinate;\nvarying vec2 vTextureCoordinate;\nuniform mat4 uModelViewProjMatrix;\nuniform mat4 uTextureMatrix;\nvoid main() {\n    gl_Position = uModelViewProjMatrix * aPosition;\n    vTextureCoordinate = (uTextureMatrix * aTextureCoordinate).xy;\n}", GLShaders.a("precision mediump float;\nvarying mediump vec2 vTextureCoordinate;\nuniform sampler2D uInputImageTexture;\nvoid main() {\n   vec4 textureColor = texture2D(uInputImageTexture, vTextureCoordinate);\n   gl_FragColor = textureColor;\n}\n")) == false) goto L32;
    L18:
        if (r0.b("precision mediump float;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoordinate;\nvarying vec2 vTextureCoordinate;\nuniform mat4 uModelViewProjMatrix;\nuniform mat4 uTextureMatrix;\nvoid main() {\n    gl_Position = uModelViewProjMatrix * aPosition;\n    vTextureCoordinate = (uTextureMatrix * aTextureCoordinate).xy;\n}", "precision mediump float;\nvarying mediump vec2 vTextureCoordinate;\nuniform sampler2D uInputImageTexture;\nvoid main() {\n   vec4 textureColor = texture2D(uInputImageTexture, vTextureCoordinate);\n   gl_FragColor = textureColor;\n}\n") == false) goto L32;
    L21:
        if (r0.b("precision mediump float;\nprecision mediump int;\nattribute vec4 aPosition;\nattribute vec2 aTextureCoordinate;\nvarying vec2 vTextureCoordinate;\nuniform mat4 uModelViewProjMatrix;\nvoid main() {\n   gl_Position = uModelViewProjMatrix * aPosition;\n   vTextureCoordinate = aTextureCoordinate;\n}\n", "precision mediump float;   \nprecision mediump int;     \nvarying vec2 vTextureCoordinate;   \nuniform sampler2D uInputTextureY;  \nuniform sampler2D uInputTextureUV; \nuniform int uIsFullRange;\nuniform mat3 uColorConversionMatrix; \nvoid main(void) {\n   vec3 rgb, yuv; \n   if (uIsFullRange == 1) {\n       yuv.x = texture2D(uInputTextureY, vTextureCoordinate).r;\n   } else {\n       yuv.x = texture2D(uInputTextureY, vTextureCoordinate).r - 0.0625;\n   }\n   yuv.yz = texture2D(uInputTextureUV, vTextureCoordinate).ra - vec2(0.5, 0.5); \n   rgb = uColorConversionMatrix * yuv;\n   gl_FragColor = vec4(rgb.z, rgb.y, rgb.x, 1.0);  \n}\n") == false) goto L32;
    L24:
        if (r0.b("precision mediump float;\nprecision mediump int;\nattribute vec4 aPosition;\nattribute vec2 aTextureCoordinate;\nvarying vec2 vTextureCoordinate;\nuniform mat4 uModelViewProjMatrix;\nvoid main() {\n   gl_Position = uModelViewProjMatrix * aPosition;\n   vTextureCoordinate = aTextureCoordinate;\n}\n", "precision mediump float;\nprecision mediump int;\nvarying vec2 vTextureCoordinate;\nuniform sampler2D uInputTextureY;\nuniform sampler2D uInputTextureU;\nuniform sampler2D uInputTextureV;\nuniform int uIsFullRange;\nuniform mat3 uColorConversionMatrix; \nvoid main(void) {\n   vec3 rgb, yuv;\n   if (uIsFullRange == 1) {\n       yuv.x = texture2D(uInputTextureY, vTextureCoordinate).r;\n   } else {\n       yuv.x = texture2D(uInputTextureY, vTextureCoordinate).r - 0.0625;\n   }\n   yuv.y = texture2D(uInputTextureU, vTextureCoordinate).r - 0.5;\n   yuv.z = texture2D(uInputTextureV, vTextureCoordinate).r - 0.5;\n   rgb = uColorConversionMatrix * yuv;\n   gl_FragColor = vec4(rgb, 1.0);\n}\n") == false) goto L32;
    L27:
        if (r0.b("precision mediump float;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoordinate;\nvarying vec2 vTextureCoordinate;\nuniform mat4 uModelViewProjMatrix;\nuniform mat4 uTextureMatrix;\nvoid main() {\n   gl_Position = uModelViewProjMatrix * aPosition;\n   vTextureCoordinate = (uTextureMatrix * aTextureCoordinate).xy;\n}\n", GLShaders.a("precision mediump float;\nvarying mediump vec2 vTextureCoordinate;\nuniform sampler2D uInputImageTexture;\nvoid main() {\n   vec4 textureColor = texture2D(uInputImageTexture, vTextureCoordinate);\n   gl_FragColor = textureColor;\n}\n")) == false) goto L32;
    L30:
        if (r0.b("precision mediump float;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoordinate;\nvarying vec2 vTextureCoordinate;\nuniform mat4 uModelViewProjMatrix;\nuniform mat4 uTextureMatrix;\nvoid main() {\n   gl_Position = uModelViewProjMatrix * aPosition;\n   vTextureCoordinate = (uTextureMatrix * aTextureCoordinate).xy;\n}\n", "precision mediump float;\nvarying mediump vec2 vTextureCoordinate;\nuniform sampler2D uInputImageTexture;\nvoid main() {\n   vec4 textureColor = texture2D(uInputImageTexture, vTextureCoordinate);\n   gl_FragColor = textureColor;\n}\n") == false) goto L32;
        goto L31
    }

    public void b() {
        Iterator<Map.Entry<ProgramType, g>> r0 = this.a.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().c();
        goto L4
    L6:
        this.a.clear();
    }

    public g c(ProgramType r2) {
        g r0 = this.a.get(r2);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return d(r2);
    }
}
