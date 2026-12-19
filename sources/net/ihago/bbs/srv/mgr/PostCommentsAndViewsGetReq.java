package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PostCommentsAndViewsGetReq extends AndroidMessage<PostCommentsAndViewsGetReq, Builder> {
    public static final ProtoAdapter<PostCommentsAndViewsGetReq> ADAPTER = null;
    public static final Parcelable.Creator<PostCommentsAndViewsGetReq> CREATOR = null;
    public static final Boolean DEFAULT_GET_COMMENTS = null;
    public static final Boolean DEFAULT_GET_VIEWS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean get_comments;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean get_views;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> ids;

    public static final class Builder extends Message.Builder<PostCommentsAndViewsGetReq, Builder> {
        public boolean get_comments;
        public boolean get_views;
        public List<String> ids;

        public Builder() {
            this.ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PostCommentsAndViewsGetReq build() {
            return new PostCommentsAndViewsGetReq(this.ids, Boolean.valueOf(this.get_comments), Boolean.valueOf(this.get_views), super.buildUnknownFields());
        }

        public Builder get_comments(Boolean r1) {
            this.get_comments = r1.booleanValue();
            return this;
        }

        public Builder get_views(Boolean r1) {
            this.get_views = r1.booleanValue();
            return this;
        }

        public Builder ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PostCommentsAndViewsGetReq> r0 = ProtoAdapter.newMessageAdapter(PostCommentsAndViewsGetReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_GET_COMMENTS = r1;
        DEFAULT_GET_VIEWS = r1;
    }

    public PostCommentsAndViewsGetReq(List<String> r2, Boolean r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public PostCommentsAndViewsGetReq(List<String> r2, Boolean r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.ids = Internal.immutableCopyOf("ids", r2);
        this.get_comments = r3;
        this.get_views = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PostCommentsAndViewsGetReq) == true) goto L8;
        return false;
    L8:
        PostCommentsAndViewsGetReq r6 = (PostCommentsAndViewsGetReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.ids.equals(r6.ids) == false) goto L17;
        if (Internal.equals(this.get_comments, r6.get_comments) == false) goto L17;
        if (Internal.equals(this.get_views, r6.get_views) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.ids.hashCode()) * 37;
        Boolean r2 = this.get_comments;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.get_views;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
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
        r0.ids = Internal.copyOf(this.ids);
        r0.get_comments = this.get_comments.booleanValue();
        r0.get_views = this.get_views.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
