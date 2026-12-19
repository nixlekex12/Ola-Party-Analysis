package net.ihago.money.api.starry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NobleConfInfo extends AndroidMessage<NobleConfInfo, Builder> {
    public static final ProtoAdapter<NobleConfInfo> ADAPTER = null;
    public static final Parcelable.Creator<NobleConfInfo> CREATOR = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final Long DEFAULT_OPEN_MAX = null;
    public static final Long DEFAULT_OPEN_MIN = null;
    public static final Long DEFAULT_RENEW_MAX = null;
    public static final Long DEFAULT_RENEW_MIN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long open_max;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long open_min;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long renew_max;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long renew_min;

    public static final class Builder extends Message.Builder<NobleConfInfo, Builder> {
        public String jump_url;
        public long open_max;
        public long open_min;
        public long renew_max;
        public long renew_min;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NobleConfInfo build() {
            return new NobleConfInfo(Long.valueOf(this.open_min), Long.valueOf(this.open_max), Long.valueOf(this.renew_min), Long.valueOf(this.renew_max), this.jump_url, super.buildUnknownFields());
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder open_max(Long r3) {
            this.open_max = r3.longValue();
            return this;
        }

        public Builder open_min(Long r3) {
            this.open_min = r3.longValue();
            return this;
        }

        public Builder renew_max(Long r3) {
            this.renew_max = r3.longValue();
            return this;
        }

        public Builder renew_min(Long r3) {
            this.renew_min = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NobleConfInfo> r0 = ProtoAdapter.newMessageAdapter(NobleConfInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPEN_MIN = 0L;
        DEFAULT_OPEN_MAX = 0L;
        DEFAULT_RENEW_MIN = 0L;
        DEFAULT_RENEW_MAX = 0L;
    }

    public NobleConfInfo(Long r8, Long r9, Long r10, Long r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public NobleConfInfo(Long r2, Long r3, Long r4, Long r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.open_min = r2;
        this.open_max = r3;
        this.renew_min = r4;
        this.renew_max = r5;
        this.jump_url = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NobleConfInfo) == true) goto L8;
        return false;
    L8:
        NobleConfInfo r6 = (NobleConfInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.open_min, r6.open_min) == false) goto L21;
        if (Internal.equals(this.open_max, r6.open_max) == false) goto L21;
        if (Internal.equals(this.renew_min, r6.renew_min) == false) goto L21;
        if (Internal.equals(this.renew_max, r6.renew_max) == false) goto L21;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.open_min;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.open_max;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.renew_min;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.renew_max;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.jump_url;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.open_min = this.open_min.longValue();
        r0.open_max = this.open_max.longValue();
        r0.renew_min = this.renew_min.longValue();
        r0.renew_max = this.renew_max.longValue();
        r0.jump_url = this.jump_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
