package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ItemGameEnt extends AndroidMessage<ItemGameEnt, Builder> {
    public static final ProtoAdapter<ItemGameEnt> ADAPTER = null;
    public static final Parcelable.Creator<ItemGameEnt> CREATOR = null;
    public static final String DEFAULT_BCOLOR = "";
    public static final String DEFAULT_BDESC = "";
    public static final String DEFAULT_DESC = "";
    public static final Long DEFAULT_ENTTYPE = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_RURL = "";
    public static final String DEFAULT_SURL = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String BColor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String BDesc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String Desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long EntType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String Name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String RURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String SURL;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<ItemGameEnt, Builder> {
        public String BColor;
        public String BDesc;
        public String Desc;
        public long EntType;
        public String Name;
        public String RURL;
        public String SURL;

        public Builder() {
        }

        public Builder BColor(String r1) {
            this.BColor = r1;
            return this;
        }

        public Builder BDesc(String r1) {
            this.BDesc = r1;
            return this;
        }

        public Builder Desc(String r1) {
            this.Desc = r1;
            return this;
        }

        public Builder EntType(Long r3) {
            this.EntType = r3.longValue();
            return this;
        }

        public Builder Name(String r1) {
            this.Name = r1;
            return this;
        }

        public Builder RURL(String r1) {
            this.RURL = r1;
            return this;
        }

        public Builder SURL(String r1) {
            this.SURL = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ItemGameEnt build() {
            return new ItemGameEnt(this.RURL, this.SURL, Long.valueOf(this.EntType), this.Name, this.Desc, this.BColor, this.BDesc, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<ItemGameEnt> r0 = ProtoAdapter.newMessageAdapter(ItemGameEnt.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ENTTYPE = 0L;
    }

    public ItemGameEnt(String r10, String r11, Long r12, String r13, String r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public ItemGameEnt(String r2, String r3, Long r4, String r5, String r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.RURL = r2;
        this.SURL = r3;
        this.EntType = r4;
        this.Name = r5;
        this.Desc = r6;
        this.BColor = r7;
        this.BDesc = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ItemGameEnt) == true) goto L8;
        return false;
    L8:
        ItemGameEnt r6 = (ItemGameEnt) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.RURL, r6.RURL) == false) goto L25;
        if (Internal.equals(this.SURL, r6.SURL) == false) goto L25;
        if (Internal.equals(this.EntType, r6.EntType) == false) goto L25;
        if (Internal.equals(this.Name, r6.Name) == false) goto L25;
        if (Internal.equals(this.Desc, r6.Desc) == false) goto L25;
        if (Internal.equals(this.BColor, r6.BColor) == false) goto L25;
        if (Internal.equals(this.BDesc, r6.BDesc) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.RURL;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.SURL;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.EntType;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.Name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.Desc;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.BColor;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.BDesc;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.RURL = this.RURL;
        r0.SURL = this.SURL;
        r0.EntType = this.EntType.longValue();
        r0.Name = this.Name;
        r0.Desc = this.Desc;
        r0.BColor = this.BColor;
        r0.BDesc = this.BDesc;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
