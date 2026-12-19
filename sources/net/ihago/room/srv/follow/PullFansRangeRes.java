package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PullFansRangeRes extends AndroidMessage<PullFansRangeRes, Builder> {
    public static final ProtoAdapter<PullFansRangeRes> ADAPTER = null;
    public static final Parcelable.Creator<PullFansRangeRes> CREATOR = null;
    public static final Long DEFAULT_NEXT = null;
    public static final Long DEFAULT_TIMESTAMP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long next;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long timestamp;

    @WireField(adapter = "net.ihago.room.srv.follow.FansUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<FansUserInfo> users;

    public static final class Builder extends Message.Builder<PullFansRangeRes, Builder> {
        public long next;
        public Page page;
        public Result result;
        public long timestamp;
        public List<FansUserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullFansRangeRes build() {
            return new PullFansRangeRes(this.result, this.page, this.users, Long.valueOf(this.timestamp), Long.valueOf(this.next), super.buildUnknownFields());
        }

        public Builder next(Long r3) {
            this.next = r3.longValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }

        public Builder users(List<FansUserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PullFansRangeRes> r0 = ProtoAdapter.newMessageAdapter(PullFansRangeRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TIMESTAMP = 0L;
        DEFAULT_NEXT = 0L;
    }

    public PullFansRangeRes(Result r8, Page r9, List<FansUserInfo> r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public PullFansRangeRes(Result r2, Page r3, List<FansUserInfo> r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.page = r3;
        this.users = Internal.immutableCopyOf("users", r4);
        this.timestamp = r5;
        this.next = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullFansRangeRes) == true) goto L8;
        return false;
    L8:
        PullFansRangeRes r6 = (PullFansRangeRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (this.users.equals(r6.users) == false) goto L21;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L21;
        if (Internal.equals(this.next, r6.next) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.users.hashCode()) * 37;
        Long r9 = this.timestamp;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.next;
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
        r0.result = this.result;
        r0.page = this.page;
        r0.users = Internal.copyOf(this.users);
        r0.timestamp = this.timestamp.longValue();
        r0.next = this.next.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
