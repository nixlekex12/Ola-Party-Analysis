package com.tp.vast;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.tp.adx.sdk.util.InnerLog;
import com.tp.adx.sdk.util.XmlUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class VastResource implements Serializable {
    public static final Companion Companion = null;
    public static final List<String> f = null;
    public static final List<String> g = null;

    @SerializedName("resource")
    @Expose
    public final String a;

    @SerializedName("type")
    @Expose
    public final Type b;

    @SerializedName("creative_type")
    @Expose
    public final CreativeType c;

    @SerializedName("width")
    @Expose
    public final int d;

    @SerializedName("height")
    @Expose
    public final int e;

    @Metadata
    public static final class Companion {

        @Metadata
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

            static {
                int[] r0 = new int[Type.values().length];
                r0[Type.STATIC_RESOURCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
            L11:
                r0[Type.HTML_RESOURCE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
            L15:
                r0[Type.IFRAME_RESOURCE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
            L6:
                $EnumSwitchMapping$0 = r0;
            }
        }

        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        public final VastResource fromVastResourceXmlManager(VastResourceXmlManager r7, int r8, int r9) {
            Intrinsics.checkNotNullParameter(r7, "resourceXmlManager");
            Type[] r0 = Type.values();
            ArrayList r1 = new ArrayList();
            int r2 = r0.length;
            int r3 = 0;
        L3:
            if (r3 >= r2) goto L9;
            Type r4 = r0[r3];
            VastResource r5 = VastResource.Companion.fromVastResourceXmlManager(r7, r4, r8, r9);
            if (r5 == null) goto L7;
            r1.add(r5);
        L7:
            r3 = r3 + 1;
            goto L3
        L9:
            return (VastResource) r.j0(r1);
        }

        @JvmStatic
        public final VastResource fromVastResourceXmlManager(VastResourceXmlManager r11, Type r12, int r13, int r14) {
            Intrinsics.checkNotNullParameter(r11, "resourceXmlManager");
            Intrinsics.checkNotNullParameter(r12, "type");
            String r0 = XmlUtils.getAttributeValue(XmlUtils.getFirstMatchingChildNode(r11.a, "StaticResource"), "creativeType");
            if (r0 == null) goto L5;
            String r1 = r0.toLowerCase();
        L6:
            CreativeType r3 = CreativeType.NONE;
            int r4 = WhenMappings.$EnumSwitchMapping$0[r12.ordinal()];
            boolean r5 = true;
            if (r4 != 1) goto L9;
            String r15 = XmlUtils.getNodeValue(XmlUtils.getFirstMatchingChildNode(r11.a, "StaticResource"));
            if (VastResource.access$getVALID_IMAGE_TYPES$cp().contains(r1) == false) goto L21;
        L24:
            if (r5 == true) goto L27;
            r15 = null;
        L27:
            CreativeType r2 = CreativeType.IMAGE;
            if (VastResource.access$getVALID_IMAGE_TYPES$cp().contains(r1) == false) goto L30;
            r3 = r2;
        L31:
            if (r3 == null) goto L32;
        L16:
            String r6 = r15;
        L17:
            CreativeType r7 = r3;
            if (r6 != null) goto L35;
            return null;
        L35:
            return new VastResource(r6, r12, r7, r13, r14);
        L32:
            r3 = CreativeType.JAVASCRIPT;
            goto L16
        L30:
            r3 = null;
            goto L31
        L21:
            if (VastResource.access$getVALID_APPLICATION_TYPES$cp().contains(r1) == true) goto L24;
            r5 = false;
            goto L24
        L9:
            if (r4 != 2) goto L11;
            Node r16 = r11.a;
            String r8 = "HTMLResource";
        L15:
            r15 = XmlUtils.getNodeValue(XmlUtils.getFirstMatchingChildNode(r16, r8));
            goto L16
        L11:
            if (r4 == 3) goto L13;
            InnerLog.d("fromVastResourceXmlManager error");
            r6 = null;
            goto L17
        L13:
            r16 = r11.a;
            r8 = "IFrameResource";
            goto L15
        L5:
            r1 = null;
            goto L6
        }
    }

    @Metadata
    public static final enum CreativeType extends Enum<CreativeType> {
        public static final CreativeType IMAGE = null;
        public static final CreativeType JAVASCRIPT = null;
        public static final CreativeType NONE = null;
        public static final /* synthetic */ CreativeType[] a = null;

        static {
            CreativeType r0 = new CreativeType("NONE", 0);
            NONE = r0;
            CreativeType r1 = new CreativeType("IMAGE", 1);
            IMAGE = r1;
            CreativeType r3 = new CreativeType("JAVASCRIPT", 2);
            JAVASCRIPT = r3;
            a = new CreativeType[]{r0, r1, r3};
        }

        public CreativeType(String r1, int r2) {
            super(r1, r2);
        }

        public static CreativeType valueOf(String r1) {
            return (CreativeType) Enum.valueOf(CreativeType.class, r1);
        }

        public static CreativeType[] values() {
            return (CreativeType[]) a.clone();
        }
    }

    @Metadata
    public static final enum Type extends Enum<Type> {
        public static final Type BLURRED_LAST_FRAME = null;
        public static final Type HTML_RESOURCE = null;
        public static final Type IFRAME_RESOURCE = null;
        public static final Type STATIC_RESOURCE = null;
        public static final /* synthetic */ Type[] a = null;

        static {
            Type r0 = new Type("HTML_RESOURCE", 0);
            HTML_RESOURCE = r0;
            Type r1 = new Type("STATIC_RESOURCE", 1);
            STATIC_RESOURCE = r1;
            Type r3 = new Type("IFRAME_RESOURCE", 2);
            IFRAME_RESOURCE = r3;
            Type r5 = new Type("BLURRED_LAST_FRAME", 3);
            BLURRED_LAST_FRAME = r5;
            a = new Type[]{r0, r1, r3, r5};
        }

        public Type(String r1, int r2) {
            super(r1, r2);
        }

        public static Type valueOf(String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            return (Type[]) a.clone();
        }
    }

    static {
        Companion = new Companion(null);
        f = r.p(new String[]{"image/jpeg", "image/png", "image/bmp", "image/gif", "image/jpg"});
        g = r.e("application/x-javascript");
    }

    public VastResource(String r2, Type r3, CreativeType r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r2, "resource");
        Intrinsics.checkNotNullParameter(r3, "type");
        Intrinsics.checkNotNullParameter(r4, "creativeType");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    public static final /* synthetic */ List access$getVALID_APPLICATION_TYPES$cp() {
        return g;
    }

    public static final /* synthetic */ List access$getVALID_IMAGE_TYPES$cp() {
        return f;
    }

    @JvmStatic
    public static final VastResource fromVastResourceXmlManager(VastResourceXmlManager r1, int r2, int r3) {
        return Companion.fromVastResourceXmlManager(r1, r2, r3);
    }

    @JvmStatic
    public static final VastResource fromVastResourceXmlManager(VastResourceXmlManager r1, Type r2, int r3, int r4) {
        return Companion.fromVastResourceXmlManager(r1, r2, r3, r4);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof VastResource) == true) goto L8;
        return false;
    L8:
        VastResource r6 = (VastResource) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L21;
        return false;
    L21:
        if (this.e == r6.e) goto L23;
        return false;
    L23:
        return true;
    }

    public final String getCorrectClickThroughUrl(String r5, String r6) {
        Type r0 = this.b;
        if (r0 == Type.HTML_RESOURCE) goto L21;
        if (r0 == Type.IFRAME_RESOURCE) goto L21;
        Type r1 = Type.STATIC_RESOURCE;
        if (r0 == r1) goto L10;
    L12:
        if (r0 != r1) goto L17;
        if (this.c == CreativeType.JAVASCRIPT) goto L21;
    L17:
        if (r0 == Type.BLURRED_LAST_FRAME) goto L24;
        return null;
    L24:
        return r5;
    L10:
        if (this.c != CreativeType.IMAGE) goto L12;
        return r5;
    L21:
        return r6;
    }

    public final CreativeType getCreativeType() {
        return this.c;
    }

    public final int getHeight() {
        return this.e;
    }

    public final String getHtmlResourceValue() {
        Type r0 = this.b;
        if (r0 == Type.HTML_RESOURCE) goto L24;
        if (r0 != Type.IFRAME_RESOURCE) goto L9;
        StringBuilder r1 = com.tp.ads.b.a("<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=\"");
        r1.append(this.d);
        r1.append("\" height=\"");
        r1.append(this.e);
        r1.append("\" src=\"");
        r1.append(this.a);
        String r2 = "\"></iframe>";
    L8:
        r1.append(r2);
        return r1.toString();
    L9:
        Type r3 = Type.STATIC_RESOURCE;
        if (r0 == r3) goto L12;
    L14:
        if (r0 != r3) goto L19;
        if (this.c != CreativeType.JAVASCRIPT) goto L19;
        r1 = com.tp.ads.b.a("<script src=\"");
        r1.append(this.a);
        r2 = "\"></script>";
    L19:
        if (r0 == Type.BLURRED_LAST_FRAME) goto L24;
        return null;
    L12:
        if (this.c != CreativeType.IMAGE) goto L14;
        r1 = com.tp.ads.b.a("<html><head></head><body style=\"margin:0;padding:0\"><img src=\"");
        r1.append(this.a);
        r2 = "\" width=\"100%\" style=\"max-width:100%;max-height:100%;\" /></body></html>";
    L24:
        return this.a;
    }

    public final String getResource() {
        return this.a;
    }

    public final Type getType() {
        return this.b;
    }

    public final int getWidth() {
        return this.d;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        int r1 = (this.b.hashCode() + r0) * 31;
        return ((((this.c.hashCode() + r1) * 31) + this.d) * 31) + this.e;
    }

    public final void initializeWebView(VastWebView r2) {
        Intrinsics.checkNotNullParameter(r2, "webView");
        if (getHtmlResourceValue() == null) goto L6;
        r2.getClass();
        return;
    }

    public String toString() {
        StringBuilder r0 = com.tp.ads.b.a("VastResource(resource='");
        r0.append(this.a);
        r0.append("', type=");
        r0.append(this.b);
        r0.append(", creativeType=");
        r0.append(this.c);
        r0.append(", width=");
        r0.append(this.d);
        r0.append(", height=");
        r0.append(this.e);
        r0.append(')');
        return r0.toString();
    }
}
