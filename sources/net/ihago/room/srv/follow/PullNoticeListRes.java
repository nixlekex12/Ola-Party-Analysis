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
public final class PullNoticeListRes extends AndroidMessage<PullNoticeListRes, Builder> {
    public static final ProtoAdapter<PullNoticeListRes> ADAPTER = null;
    public static final Parcelable.Creator<PullNoticeListRes> CREATOR = null;
    public static final Long DEFAULT_PAGE_SIZE = null;
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.follow.Error#ADAPTER", tag = 1)
    public final Error err;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long page_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> uids;

    @WireField(adapter = "net.ihago.room.srv.follow.NoticeUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<NoticeUserInfo> users;

    public static final class Builder extends Message.Builder<PullNoticeListRes, Builder> {
        public Error err;
        public long page_size;
        public String token;
        public List<Long> uids;
        public List<NoticeUserInfo> users;

        public Builder() {
            this.uids = Internal.newMutableList();
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullNoticeListRes build() {
            return new PullNoticeListRes(this.err, this.uids, this.users, Long.valueOf(this.page_size), this.token, super.buildUnknownFields());
        }

        public Builder err(Error r1) {
            this.err = r1;
            return this;
        }

        public Builder page_size(Long r3) {
            this.page_size = r3.longValue();
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }

        public Builder users(List<NoticeUserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PullNoticeListRes> r0 = ProtoAdapter.newMessageAdapter(PullNoticeListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PAGE_SIZE = 0L;
    }

    public PullNoticeListRes(Error r8, List<Long> r9, List<NoticeUserInfo> r10, Long r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public PullNoticeListRes(Error r2, List<Long> r3, List<NoticeUserInfo> r4, Long r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.err = r2;
        this.uids = Internal.immutableCopyOf("uids", r3);
        this.users = Internal.immutableCopyOf("users", r4);
        this.page_size = r5;
        this.token = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullNoticeListRes) == true) goto L8;
        return false;
    L8:
        PullNoticeListRes r6 = (PullNoticeListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.err, r6.err) == false) goto L21;
        if (this.uids.equals(r6.uids) == false) goto L21;
        if (this.users.equals(r6.users) == false) goto L21;
        if (Internal.equals(this.page_size, r6.page_size) == false) goto L21;
        if (Internal.equals(this.token, r6.token) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Error r2 = this.err;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((r1 + r4) * 37) + this.uids.hashCode()) * 37) + this.users.hashCode()) * 37;
        Long r6 = this.page_size;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.token;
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
        r0.err = this.err;
        r0.uids = Internal.copyOf(this.uids);
        r0.users = Internal.copyOf(this.users);
        r0.page_size = this.page_size.longValue();
        r0.token = this.token;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
