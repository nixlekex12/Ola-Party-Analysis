package net.ihago.money.api.anchortask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TemporaryInfo extends AndroidMessage<TemporaryInfo, Builder> {
    public static final ProtoAdapter<TemporaryInfo> ADAPTER = null;
    public static final Parcelable.Creator<TemporaryInfo> CREATOR = null;
    public static final Long DEFAULT_EXPIRE = null;
    public static final String DEFAULT_PIC_URL = "";
    public static final String DEFAULT_TIP_MSG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long expire;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String tip_msg;

    public static final class Builder extends Message.Builder<TemporaryInfo, Builder> {
        public long expire;
        public String pic_url;
        public String tip_msg;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TemporaryInfo build() {
            return new TemporaryInfo(this.pic_url, this.tip_msg, Long.valueOf(this.expire), super.buildUnknownFields());
        }

        public Builder expire(Long r3) {
            this.expire = r3.longValue();
            return this;
        }

        public Builder pic_url(String r1) {
            this.pic_url = r1;
            return this;
        }

        public Builder tip_msg(String r1) {
            this.tip_msg = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TemporaryInfo> r0 = ProtoAdapter.newMessageAdapter(TemporaryInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EXPIRE = 0L;
    }

    public TemporaryInfo(String r2, String r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public TemporaryInfo(String r2, String r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.pic_url = r2;
        this.tip_msg = r3;
        this.expire = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TemporaryInfo) == true) goto L8;
        return false;
    L8:
        TemporaryInfo r6 = (TemporaryInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.pic_url, r6.pic_url) == false) goto L17;
        if (Internal.equals(this.tip_msg, r6.tip_msg) == false) goto L17;
        if (Internal.equals(this.expire, r6.expire) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.pic_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.tip_msg;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.expire;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.pic_url = this.pic_url;
        r0.tip_msg = this.tip_msg;
        r0.expire = this.expire.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
