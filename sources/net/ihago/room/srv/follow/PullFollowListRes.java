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
public final class PullFollowListRes extends AndroidMessage<PullFollowListRes, Builder> {
    public static final ProtoAdapter<PullFollowListRes> ADAPTER = null;
    public static final Parcelable.Creator<PullFollowListRes> CREATOR = null;
    public static final Long DEFAULT_PAGE_SIZE = null;
    public static final Long DEFAULT_TOTAL = null;
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.follow.Error#ADAPTER", tag = 1)
    public final Error err;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long page_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long total;

    @WireField(adapter = "net.ihago.room.srv.follow.FollowUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<FollowUserInfo> users;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long version;

    public static final class Builder extends Message.Builder<PullFollowListRes, Builder> {
        public Error err;
        public long page_size;
        public long total;
        public List<FollowUserInfo> users;
        public long version;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullFollowListRes build() {
            return new PullFollowListRes(this.err, Long.valueOf(this.version), this.users, Long.valueOf(this.page_size), Long.valueOf(this.total), super.buildUnknownFields());
        }

        public Builder err(Error r1) {
            this.err = r1;
            return this;
        }

        public Builder page_size(Long r3) {
            this.page_size = r3.longValue();
            return this;
        }

        public Builder total(Long r3) {
            this.total = r3.longValue();
            return this;
        }

        public Builder users(List<FollowUserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }

        public Builder version(Long r3) {
            this.version = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PullFollowListRes> r0 = ProtoAdapter.newMessageAdapter(PullFollowListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VERSION = 0L;
        DEFAULT_PAGE_SIZE = 0L;
        DEFAULT_TOTAL = 0L;
    }

    public PullFollowListRes(Error r8, Long r9, List<FollowUserInfo> r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public PullFollowListRes(Error r2, Long r3, List<FollowUserInfo> r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.err = r2;
        this.version = r3;
        this.users = Internal.immutableCopyOf("users", r4);
        this.page_size = r5;
        this.total = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullFollowListRes) == true) goto L8;
        return false;
    L8:
        PullFollowListRes r6 = (PullFollowListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.err, r6.err) == false) goto L21;
        if (Internal.equals(this.version, r6.version) == false) goto L21;
        if (this.users.equals(r6.users) == false) goto L21;
        if (Internal.equals(this.page_size, r6.page_size) == false) goto L21;
        if (Internal.equals(this.total, r6.total) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Error r2 = this.err;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.version;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.users.hashCode()) * 37;
        Long r9 = this.page_size;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.total;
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
        r0.err = this.err;
        r0.version = this.version.longValue();
        r0.users = Internal.copyOf(this.users);
        r0.page_size = this.page_size.longValue();
        r0.total = this.total.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
