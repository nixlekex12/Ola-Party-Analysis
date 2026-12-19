package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PullFansListRes extends AndroidMessage<PullFansListRes, Builder> {
    public static final ProtoAdapter<PullFansListRes> ADAPTER = null;
    public static final Parcelable.Creator<PullFansListRes> CREATOR = null;
    public static final Long DEFAULT_NEXT = null;
    public static final Long DEFAULT_PAGE_SIZE = null;
    public static final Long DEFAULT_TIMESTAMP = null;
    public static final Long DEFAULT_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.follow.Error#ADAPTER", tag = 1)
    public final Error err;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long next;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long page_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long total;

    @WireField(adapter = "net.ihago.room.srv.follow.FansUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<FansUserInfo> users;

    public static final class Builder extends Message.Builder<PullFansListRes, Builder> {
        public Error err;
        public long next;
        public long page_size;
        public long timestamp;
        public long total;
        public List<FansUserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullFansListRes build() {
            return new PullFansListRes(this.err, Long.valueOf(this.page_size), Long.valueOf(this.total), this.users, Long.valueOf(this.timestamp), Long.valueOf(this.next), super.buildUnknownFields());
        }

        public Builder err(Error r1) {
            this.err = r1;
            return this;
        }

        public Builder next(Long r3) {
            this.next = r3.longValue();
            return this;
        }

        public Builder page_size(Long r3) {
            this.page_size = r3.longValue();
            return this;
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }

        public Builder total(Long r3) {
            this.total = r3.longValue();
            return this;
        }

        public Builder users(List<FansUserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PullFansListRes> r0 = ProtoAdapter.newMessageAdapter(PullFansListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PAGE_SIZE = 0L;
        DEFAULT_TOTAL = 0L;
        DEFAULT_TIMESTAMP = 0L;
        DEFAULT_NEXT = 0L;
    }

    public PullFansListRes(Error r9, Long r10, Long r11, List<FansUserInfo> r12, Long r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public PullFansListRes(Error r2, Long r3, Long r4, List<FansUserInfo> r5, Long r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.err = r2;
        this.page_size = r3;
        this.total = r4;
        this.users = Internal.immutableCopyOf("users", r5);
        this.timestamp = r6;
        this.next = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullFansListRes) == true) goto L8;
        return false;
    L8:
        PullFansListRes r6 = (PullFansListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.err, r6.err) == false) goto L23;
        if (Internal.equals(this.page_size, r6.page_size) == false) goto L23;
        if (Internal.equals(this.total, r6.total) == false) goto L23;
        if (this.users.equals(r6.users) == false) goto L23;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L23;
        if (Internal.equals(this.next, r6.next) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Error r2 = this.err;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.page_size;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.total;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.users.hashCode()) * 37;
        Long r12 = this.timestamp;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.next;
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
        r0.err = this.err;
        r0.page_size = this.page_size.longValue();
        r0.total = this.total.longValue();
        r0.users = Internal.copyOf(this.users);
        r0.timestamp = this.timestamp.longValue();
        r0.next = this.next.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
