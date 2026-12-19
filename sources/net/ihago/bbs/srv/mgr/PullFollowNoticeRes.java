package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PullFollowNoticeRes extends AndroidMessage<PullFollowNoticeRes, Builder> {
    public static final ProtoAdapter<PullFollowNoticeRes> ADAPTER = null;
    public static final Parcelable.Creator<PullFollowNoticeRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 12)
    public final List<String> ids;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 10)
    public final List<Long> uids;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.FollowNotice#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<FollowNotice> users;

    public static final class Builder extends Message.Builder<PullFollowNoticeRes, Builder> {
        public List<String> ids;
        public Result result;
        public List<Long> uids;
        public List<FollowNotice> users;

        public Builder() {
            this.uids = Internal.newMutableList();
            this.users = Internal.newMutableList();
            this.ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullFollowNoticeRes build() {
            return new PullFollowNoticeRes(this.result, this.uids, this.users, this.ids, super.buildUnknownFields());
        }

        public Builder ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.ids = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }

        public Builder users(List<FollowNotice> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PullFollowNoticeRes> r0 = ProtoAdapter.newMessageAdapter(PullFollowNoticeRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public PullFollowNoticeRes(Result r7, List<Long> r8, List<FollowNotice> r9, List<String> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PullFollowNoticeRes(Result r2, List<Long> r3, List<FollowNotice> r4, List<String> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.uids = Internal.immutableCopyOf("uids", r3);
        this.users = Internal.immutableCopyOf("users", r4);
        this.ids = Internal.immutableCopyOf("ids", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullFollowNoticeRes) == true) goto L8;
        return false;
    L8:
        PullFollowNoticeRes r6 = (PullFollowNoticeRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.uids.equals(r6.uids) == false) goto L19;
        if (this.users.equals(r6.users) == false) goto L19;
        if (this.ids.equals(r6.ids) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((((r1 + r3) * 37) + this.uids.hashCode()) * 37) + this.users.hashCode()) * 37) + this.ids.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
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
        r0.uids = Internal.copyOf(this.uids);
        r0.users = Internal.copyOf(this.users);
        r0.ids = Internal.copyOf(this.ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
