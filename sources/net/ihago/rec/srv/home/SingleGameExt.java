package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleGameExt extends AndroidMessage<SingleGameExt, Builder> {
    public static final ProtoAdapter<SingleGameExt> ADAPTER = null;
    public static final Parcelable.Creator<SingleGameExt> CREATOR = null;
    public static final String DEFAULT_ANIMLEFTBOTTOM = "";
    public static final String DEFAULT_ANIMLEFTTOP = "";
    public static final String DEFAULT_ANIMRIGHTCENTER = "";
    public static final String DEFAULT_IMBANNERURL = "";
    public static final String DEFAULT_SCORETYPE = "";
    public static final String DEFAULT_SHAREBACKGROUNDURL = "";
    public static final String DEFAULT_TMPBACKGROUNDURL = "";
    public static final String DEFAULT_VIEWCOLOR = "";
    public static final Integer DEFAULT_WINTYPE = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String AnimLeftBottom;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String AnimLeftTop;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String AnimRightCenter;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String ImBannerUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String ScoreType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String ShareBackGroundUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String TmpBackGroundUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String ViewColor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer WinType;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<SingleGameExt, Builder> {
        public String AnimLeftBottom;
        public String AnimLeftTop;
        public String AnimRightCenter;
        public String ImBannerUrl;
        public String ScoreType;
        public String ShareBackGroundUrl;
        public String TmpBackGroundUrl;
        public String ViewColor;
        public int WinType;

        public Builder() {
        }

        public Builder AnimLeftBottom(String r1) {
            this.AnimLeftBottom = r1;
            return this;
        }

        public Builder AnimLeftTop(String r1) {
            this.AnimLeftTop = r1;
            return this;
        }

        public Builder AnimRightCenter(String r1) {
            this.AnimRightCenter = r1;
            return this;
        }

        public Builder ImBannerUrl(String r1) {
            this.ImBannerUrl = r1;
            return this;
        }

        public Builder ScoreType(String r1) {
            this.ScoreType = r1;
            return this;
        }

        public Builder ShareBackGroundUrl(String r1) {
            this.ShareBackGroundUrl = r1;
            return this;
        }

        public Builder TmpBackGroundUrl(String r1) {
            this.TmpBackGroundUrl = r1;
            return this;
        }

        public Builder ViewColor(String r1) {
            this.ViewColor = r1;
            return this;
        }

        public Builder WinType(Integer r1) {
            this.WinType = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SingleGameExt build() {
            return new SingleGameExt(Integer.valueOf(this.WinType), this.ScoreType, this.AnimLeftBottom, this.AnimLeftTop, this.AnimRightCenter, this.ImBannerUrl, this.ShareBackGroundUrl, this.ViewColor, this.TmpBackGroundUrl, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<SingleGameExt> r0 = ProtoAdapter.newMessageAdapter(SingleGameExt.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_WINTYPE = 0;
    }

    public SingleGameExt(Integer r12, String r13, String r14, String r15, String r16, String r17, String r18, String r19, String r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public SingleGameExt(Integer r2, String r3, String r4, String r5, String r6, String r7, String r8, String r9, String r10, ByteString r11) {
        super(ADAPTER, r11);
        this.WinType = r2;
        this.ScoreType = r3;
        this.AnimLeftBottom = r4;
        this.AnimLeftTop = r5;
        this.AnimRightCenter = r6;
        this.ImBannerUrl = r7;
        this.ShareBackGroundUrl = r8;
        this.ViewColor = r9;
        this.TmpBackGroundUrl = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SingleGameExt) == true) goto L8;
        return false;
    L8:
        SingleGameExt r6 = (SingleGameExt) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.WinType, r6.WinType) == false) goto L29;
        if (Internal.equals(this.ScoreType, r6.ScoreType) == false) goto L29;
        if (Internal.equals(this.AnimLeftBottom, r6.AnimLeftBottom) == false) goto L29;
        if (Internal.equals(this.AnimLeftTop, r6.AnimLeftTop) == false) goto L29;
        if (Internal.equals(this.AnimRightCenter, r6.AnimRightCenter) == false) goto L29;
        if (Internal.equals(this.ImBannerUrl, r6.ImBannerUrl) == false) goto L29;
        if (Internal.equals(this.ShareBackGroundUrl, r6.ShareBackGroundUrl) == false) goto L29;
        if (Internal.equals(this.ViewColor, r6.ViewColor) == false) goto L29;
        if (Internal.equals(this.TmpBackGroundUrl, r6.TmpBackGroundUrl) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.WinType;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.ScoreType;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.AnimLeftBottom;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.AnimLeftTop;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.AnimRightCenter;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.ImBannerUrl;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.ShareBackGroundUrl;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.ViewColor;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.TmpBackGroundUrl;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.WinType = this.WinType.intValue();
        r0.ScoreType = this.ScoreType;
        r0.AnimLeftBottom = this.AnimLeftBottom;
        r0.AnimLeftTop = this.AnimLeftTop;
        r0.AnimRightCenter = this.AnimRightCenter;
        r0.ImBannerUrl = this.ImBannerUrl;
        r0.ShareBackGroundUrl = this.ShareBackGroundUrl;
        r0.ViewColor = this.ViewColor;
        r0.TmpBackGroundUrl = this.TmpBackGroundUrl;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
