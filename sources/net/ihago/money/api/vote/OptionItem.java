package net.ihago.money.api.vote;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class OptionItem extends AndroidMessage<OptionItem, Builder> {
    public static final ProtoAdapter<OptionItem> ADAPTER = null;
    public static final Parcelable.Creator<OptionItem> CREATOR = null;
    public static final String DEFAULT_DETAILS = "";
    public static final Long DEFAULT_ID = null;
    public static final Integer DEFAULT_MODE = null;
    public static final Long DEFAULT_NUM = null;
    public static final String DEFAULT_TEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String text;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 10)
    public final UserInfo uinfo;

    public static final class Builder extends Message.Builder<OptionItem, Builder> {
        public String details;
        public long id;
        public int mode;
        public long num;
        public String text;
        public UserInfo uinfo;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public OptionItem build() {
            return new OptionItem(Long.valueOf(this.id), Integer.valueOf(this.mode), this.uinfo, this.text, Long.valueOf(this.num), this.details, super.buildUnknownFields());
        }

        public Builder details(String r1) {
            this.details = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder mode(Integer r1) {
            this.mode = r1.intValue();
            return this;
        }

        public Builder num(Long r3) {
            this.num = r3.longValue();
            return this;
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }

        public Builder uinfo(UserInfo r1) {
            this.uinfo = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<OptionItem> r0 = ProtoAdapter.newMessageAdapter(OptionItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_MODE = 0;
        DEFAULT_NUM = 0L;
    }

    public OptionItem(Long r9, Integer r10, UserInfo r11, String r12, Long r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public OptionItem(Long r2, Integer r3, UserInfo r4, String r5, Long r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.id = r2;
        this.mode = r3;
        this.uinfo = r4;
        this.text = r5;
        this.num = r6;
        this.details = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof OptionItem) == true) goto L8;
        return false;
    L8:
        OptionItem r6 = (OptionItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L23;
        if (Internal.equals(this.mode, r6.mode) == false) goto L23;
        if (Internal.equals(this.uinfo, r6.uinfo) == false) goto L23;
        if (Internal.equals(this.text, r6.text) == false) goto L23;
        if (Internal.equals(this.num, r6.num) == false) goto L23;
        if (Internal.equals(this.details, r6.details) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.mode;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        UserInfo r9 = this.uinfo;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.text;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.num;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.details;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id.longValue();
        r0.mode = this.mode.intValue();
        r0.uinfo = this.uinfo;
        r0.text = this.text;
        r0.num = this.num.longValue();
        r0.details = this.details;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
