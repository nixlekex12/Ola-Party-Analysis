package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ItemClientEnt extends AndroidMessage<ItemClientEnt, Builder> {
    public static final ProtoAdapter<ItemClientEnt> ADAPTER = null;
    public static final Parcelable.Creator<ItemClientEnt> CREATOR = null;
    public static final String DEFAULT_BGCOLOR = "";
    public static final String DEFAULT_BGURL = "";
    public static final Integer DEFAULT_COVERUITYPE = null;
    public static final Long DEFAULT_ENTTYPE = null;
    public static final Boolean DEFAULT_GCLASSIFYPOINT = null;
    public static final Boolean DEFAULT_GRANKPOINT = null;
    public static final Long DEFAULT_ID = null;
    public static final String DEFAULT_JUMPURL = "";
    public static final String DEFAULT_NAME = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String BgColor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String BgURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer CoverUIType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long EntType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean GClassifyPoint;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean GRankPoint;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long ID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String JumpURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String Name;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<ItemClientEnt, Builder> {
        public String BgColor;
        public String BgURL;
        public int CoverUIType;
        public long EntType;
        public boolean GClassifyPoint;
        public boolean GRankPoint;
        public long ID;
        public String JumpURL;
        public String Name;

        public Builder() {
        }

        public Builder BgColor(String r1) {
            this.BgColor = r1;
            return this;
        }

        public Builder BgURL(String r1) {
            this.BgURL = r1;
            return this;
        }

        public Builder CoverUIType(Integer r1) {
            this.CoverUIType = r1.intValue();
            return this;
        }

        public Builder EntType(Long r3) {
            this.EntType = r3.longValue();
            return this;
        }

        public Builder GClassifyPoint(Boolean r1) {
            this.GClassifyPoint = r1.booleanValue();
            return this;
        }

        public Builder GRankPoint(Boolean r1) {
            this.GRankPoint = r1.booleanValue();
            return this;
        }

        public Builder ID(Long r3) {
            this.ID = r3.longValue();
            return this;
        }

        public Builder JumpURL(String r1) {
            this.JumpURL = r1;
            return this;
        }

        public Builder Name(String r1) {
            this.Name = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ItemClientEnt build() {
            return new ItemClientEnt(Long.valueOf(this.ID), Long.valueOf(this.EntType), this.Name, this.BgURL, this.BgColor, this.JumpURL, Boolean.valueOf(this.GRankPoint), Boolean.valueOf(this.GClassifyPoint), Integer.valueOf(this.CoverUIType), super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<ItemClientEnt> r0 = ProtoAdapter.newMessageAdapter(ItemClientEnt.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_ENTTYPE = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_GRANKPOINT = r1;
        DEFAULT_GCLASSIFYPOINT = r1;
        DEFAULT_COVERUITYPE = 0;
    }

    public ItemClientEnt(Long r12, Long r13, String r14, String r15, String r16, String r17, Boolean r18, Boolean r19, Integer r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public ItemClientEnt(Long r2, Long r3, String r4, String r5, String r6, String r7, Boolean r8, Boolean r9, Integer r10, ByteString r11) {
        super(ADAPTER, r11);
        this.ID = r2;
        this.EntType = r3;
        this.Name = r4;
        this.BgURL = r5;
        this.BgColor = r6;
        this.JumpURL = r7;
        this.GRankPoint = r8;
        this.GClassifyPoint = r9;
        this.CoverUIType = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ItemClientEnt) == true) goto L8;
        return false;
    L8:
        ItemClientEnt r6 = (ItemClientEnt) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.ID, r6.ID) == false) goto L29;
        if (Internal.equals(this.EntType, r6.EntType) == false) goto L29;
        if (Internal.equals(this.Name, r6.Name) == false) goto L29;
        if (Internal.equals(this.BgURL, r6.BgURL) == false) goto L29;
        if (Internal.equals(this.BgColor, r6.BgColor) == false) goto L29;
        if (Internal.equals(this.JumpURL, r6.JumpURL) == false) goto L29;
        if (Internal.equals(this.GRankPoint, r6.GRankPoint) == false) goto L29;
        if (Internal.equals(this.GClassifyPoint, r6.GClassifyPoint) == false) goto L29;
        if (Internal.equals(this.CoverUIType, r6.CoverUIType) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.ID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.EntType;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.Name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.BgURL;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.BgColor;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.JumpURL;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.GRankPoint;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.GClassifyPoint;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.CoverUIType;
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
        r0.ID = this.ID.longValue();
        r0.EntType = this.EntType.longValue();
        r0.Name = this.Name;
        r0.BgURL = this.BgURL;
        r0.BgColor = this.BgColor;
        r0.JumpURL = this.JumpURL;
        r0.GRankPoint = this.GRankPoint.booleanValue();
        r0.GClassifyPoint = this.GClassifyPoint.booleanValue();
        r0.CoverUIType = this.CoverUIType.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
