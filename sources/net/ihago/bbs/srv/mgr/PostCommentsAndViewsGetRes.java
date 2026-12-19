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
public final class PostCommentsAndViewsGetRes extends AndroidMessage<PostCommentsAndViewsGetRes, Builder> {
    public static final ProtoAdapter<PostCommentsAndViewsGetRes> ADAPTER = null;
    public static final Parcelable.Creator<PostCommentsAndViewsGetRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> comments;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> views;

    public static final class Builder extends Message.Builder<PostCommentsAndViewsGetRes, Builder> {
        public List<Long> comments;
        public Result result;
        public List<Long> views;

        public Builder() {
            this.comments = Internal.newMutableList();
            this.views = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PostCommentsAndViewsGetRes build() {
            return new PostCommentsAndViewsGetRes(this.result, this.comments, this.views, super.buildUnknownFields());
        }

        public Builder comments(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.comments = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder views(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.views = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PostCommentsAndViewsGetRes> r0 = ProtoAdapter.newMessageAdapter(PostCommentsAndViewsGetRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public PostCommentsAndViewsGetRes(Result r2, List<Long> r3, List<Long> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public PostCommentsAndViewsGetRes(Result r2, List<Long> r3, List<Long> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.comments = Internal.immutableCopyOf("comments", r3);
        this.views = Internal.immutableCopyOf("views", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PostCommentsAndViewsGetRes) == true) goto L8;
        return false;
    L8:
        PostCommentsAndViewsGetRes r6 = (PostCommentsAndViewsGetRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.comments.equals(r6.comments) == false) goto L17;
        if (this.views.equals(r6.views) == false) goto L17;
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
        int r4 = ((((r1 + r3) * 37) + this.comments.hashCode()) * 37) + this.views.hashCode();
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
        r0.comments = Internal.copyOf(this.comments);
        r0.views = Internal.copyOf(this.views);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
