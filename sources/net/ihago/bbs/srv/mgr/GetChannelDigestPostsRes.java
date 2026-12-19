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
public final class GetChannelDigestPostsRes extends AndroidMessage<GetChannelDigestPostsRes, Builder> {
    public static final ProtoAdapter<GetChannelDigestPostsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetChannelDigestPostsRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<PostInfo> posts;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetChannelDigestPostsRes, Builder> {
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
        public GetChannelDigestPostsRes build() {
            return new GetChannelDigestPostsRes(this.result, this.page, this.posts, super.buildUnknownFields());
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
        ProtoAdapter<GetChannelDigestPostsRes> r0 = ProtoAdapter.newMessageAdapter(GetChannelDigestPostsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetChannelDigestPostsRes(Result r2, Page r3, List<PostInfo> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetChannelDigestPostsRes(Result r2, Page r3, List<PostInfo> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.page = r3;
        this.posts = Internal.immutableCopyOf("posts", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetChannelDigestPostsRes) == true) goto L8;
        return false;
    L8:
        GetChannelDigestPostsRes r6 = (GetChannelDigestPostsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.page, r6.page) == false) goto L17;
        if (this.posts.equals(r6.posts) == false) goto L17;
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
        int r7 = ((r5 + r3) * 37) + this.posts.hashCode();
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
        r0.posts = Internal.copyOf(this.posts);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
