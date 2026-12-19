package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import biz.UserInfo;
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
public final class GetBookUsersRes extends AndroidMessage<GetBookUsersRes, Builder> {
    public static final ProtoAdapter<GetBookUsersRes> ADAPTER = null;
    public static final Parcelable.Creator<GetBookUsersRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 11)
    public final List<Long> book_times;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<UserInfo> book_users;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetBookUsersRes, Builder> {
        public List<Long> book_times;
        public List<UserInfo> book_users;
        public Page page;
        public Result result;

        public Builder() {
            this.book_users = Internal.newMutableList();
            this.book_times = Internal.newMutableList();
        }

        public Builder book_times(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.book_times = r1;
            return this;
        }

        public Builder book_users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.book_users = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBookUsersRes build() {
            return new GetBookUsersRes(this.result, this.page, this.book_users, this.book_times, super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetBookUsersRes> r0 = ProtoAdapter.newMessageAdapter(GetBookUsersRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetBookUsersRes(Result r7, Page r8, List<UserInfo> r9, List<Long> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetBookUsersRes(Result r2, Page r3, List<UserInfo> r4, List<Long> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.page = r3;
        this.book_users = Internal.immutableCopyOf("book_users", r4);
        this.book_times = Internal.immutableCopyOf("book_times", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBookUsersRes) == true) goto L8;
        return false;
    L8:
        GetBookUsersRes r6 = (GetBookUsersRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (this.book_users.equals(r6.book_users) == false) goto L19;
        if (this.book_times.equals(r6.book_times) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((r5 + r3) * 37) + this.book_users.hashCode()) * 37) + this.book_times.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.book_users = Internal.copyOf(this.book_users);
        r0.book_times = Internal.copyOf(this.book_times);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
