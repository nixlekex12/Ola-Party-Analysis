package net.ihago.bbs.srv.mgr;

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

/* JADX INFO: loaded from: classes10.dex */
public final class GetUserPostInfoRes extends AndroidMessage<GetUserPostInfoRes, Builder> {
    public static final ProtoAdapter<GetUserPostInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserPostInfoRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.ExtraUserData#ADAPTER", tag = 11)
    public final ExtraUserData extra_user_data;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<PostInfo> posts;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetUserPostInfoRes, Builder> {
        public ExtraUserData extra_user_data;
        public Page page;
        public List<PostInfo> posts;
        public Result result;

        public Builder() {
            this.posts = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserPostInfoRes build() {
            return new GetUserPostInfoRes(this.result, this.page, this.posts, this.extra_user_data, super.buildUnknownFields());
        }

        public Builder extra_user_data(ExtraUserData r1) {
            this.extra_user_data = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder posts(List<PostInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.posts = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserPostInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetUserPostInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetUserPostInfoRes(Result r7, Page r8, List<PostInfo> r9, ExtraUserData r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetUserPostInfoRes(Result r2, Page r3, List<PostInfo> r4, ExtraUserData r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.page = r3;
        this.posts = Internal.immutableCopyOf("posts", r4);
        this.extra_user_data = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserPostInfoRes) == true) goto L8;
        return false;
    L8:
        GetUserPostInfoRes r6 = (GetUserPostInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (this.posts.equals(r6.posts) == false) goto L19;
        if (Internal.equals(this.extra_user_data, r6.extra_user_data) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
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
        int r8 = (((r5 + r7) * 37) + this.posts.hashCode()) * 37;
        ExtraUserData r9 = this.extra_user_data;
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
        r0.result = this.result;
        r0.page = this.page;
        r0.posts = Internal.copyOf(this.posts);
        r0.extra_user_data = this.extra_user_data;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
