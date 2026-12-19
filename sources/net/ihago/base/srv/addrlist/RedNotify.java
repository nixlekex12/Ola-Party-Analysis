package net.ihago.base.srv.addrlist;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class RedNotify extends AndroidMessage<RedNotify, Builder> {
    public static final ProtoAdapter<RedNotify> ADAPTER = null;
    public static final Parcelable.Creator<RedNotify> CREATOR = null;
    public static final Long DEFAULT_ALL_COUNT = null;
    public static final Long DEFAULT_FB_COUNT = null;
    public static final Long DEFAULT_PHONE_COUNT = null;
    public static final Long DEFAULT_ZALO_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long all_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long fb_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long phone_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long zalo_count;

    public static final class Builder extends Message.Builder<RedNotify, Builder> {
        public long all_count;
        public long fb_count;
        public long phone_count;
        public long zalo_count;

        public Builder() {
        }

        public Builder all_count(Long r3) {
            this.all_count = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RedNotify build() {
            return new RedNotify(Long.valueOf(this.all_count), Long.valueOf(this.phone_count), Long.valueOf(this.fb_count), Long.valueOf(this.zalo_count), super.buildUnknownFields());
        }

        public Builder fb_count(Long r3) {
            this.fb_count = r3.longValue();
            return this;
        }

        public Builder phone_count(Long r3) {
            this.phone_count = r3.longValue();
            return this;
        }

        public Builder zalo_count(Long r3) {
            this.zalo_count = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RedNotify> r0 = ProtoAdapter.newMessageAdapter(RedNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ALL_COUNT = 0L;
        DEFAULT_PHONE_COUNT = 0L;
        DEFAULT_FB_COUNT = 0L;
        DEFAULT_ZALO_COUNT = 0L;
    }

    public RedNotify(Long r7, Long r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public RedNotify(Long r2, Long r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.all_count = r2;
        this.phone_count = r3;
        this.fb_count = r4;
        this.zalo_count = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RedNotify) == true) goto L8;
        return false;
    L8:
        RedNotify r6 = (RedNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.all_count, r6.all_count) == false) goto L19;
        if (Internal.equals(this.phone_count, r6.phone_count) == false) goto L19;
        if (Internal.equals(this.fb_count, r6.fb_count) == false) goto L19;
        if (Internal.equals(this.zalo_count, r6.zalo_count) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.all_count;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.phone_count;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.fb_count;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.zalo_count;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.all_count = this.all_count.longValue();
        r0.phone_count = this.phone_count.longValue();
        r0.fb_count = this.fb_count.longValue();
        r0.zalo_count = this.zalo_count.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
