package net.ihago.money.api.interact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GuideNotify extends AndroidMessage<GuideNotify, Builder> {
    public static final ProtoAdapter<GuideNotify> ADAPTER = null;
    public static final Parcelable.Creator<GuideNotify> CREATOR = null;
    public static final Long DEFAULT_COUNT_DOWN_TIME = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long count_down_time;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 3)
    public final Reward free_gift;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    public static final class Builder extends Message.Builder<GuideNotify, Builder> {
        public long count_down_time;
        public Reward free_gift;
        public Header header;
        public int uri;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GuideNotify build() {
            return new GuideNotify(this.header, Integer.valueOf(this.uri), this.free_gift, Long.valueOf(this.count_down_time), super.buildUnknownFields());
        }

        public Builder count_down_time(Long r3) {
            this.count_down_time = r3.longValue();
            return this;
        }

        public Builder free_gift(Reward r1) {
            this.free_gift = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GuideNotify> r0 = ProtoAdapter.newMessageAdapter(GuideNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
        DEFAULT_COUNT_DOWN_TIME = 0L;
    }

    public GuideNotify(Header r7, Integer r8, Reward r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GuideNotify(Header r2, Integer r3, Reward r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.header = r2;
        this.uri = r3;
        this.free_gift = r4;
        this.count_down_time = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GuideNotify) == true) goto L8;
        return false;
    L8:
        GuideNotify r6 = (GuideNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L19;
        if (Internal.equals(this.uri, r6.uri) == false) goto L19;
        if (Internal.equals(this.free_gift, r6.free_gift) == false) goto L19;
        if (Internal.equals(this.count_down_time, r6.count_down_time) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Reward r9 = this.free_gift;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.count_down_time;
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
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.free_gift = this.free_gift;
        r0.count_down_time = this.count_down_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
