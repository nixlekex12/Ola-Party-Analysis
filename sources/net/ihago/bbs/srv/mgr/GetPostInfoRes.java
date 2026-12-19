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
public final class GetPostInfoRes extends AndroidMessage<GetPostInfoRes, Builder> {
    public static final ProtoAdapter<GetPostInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPostInfoRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", tag = 10)
    public final PostInfo info;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.LikeItem#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<LikeItem> like_items;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.AlbumInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<AlbumInfo> list;

    @WireField(adapter = "common.Page#ADAPTER", tag = 12)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetPostInfoRes, Builder> {
        public PostInfo info;
        public List<LikeItem> like_items;
        public List<AlbumInfo> list;
        public Page page;
        public Result result;

        public Builder() {
            this.like_items = Internal.newMutableList();
            this.list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPostInfoRes build() {
            return new GetPostInfoRes(this.result, this.info, this.like_items, this.page, this.list, super.buildUnknownFields());
        }

        public Builder info(PostInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder like_items(List<LikeItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.like_items = r1;
            return this;
        }

        public Builder list(List<AlbumInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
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
    }

    static {
        ProtoAdapter<GetPostInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetPostInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetPostInfoRes(Result r8, PostInfo r9, List<LikeItem> r10, Page r11, List<AlbumInfo> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetPostInfoRes(Result r2, PostInfo r3, List<LikeItem> r4, Page r5, List<AlbumInfo> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.info = r3;
        this.like_items = Internal.immutableCopyOf("like_items", r4);
        this.page = r5;
        this.list = Internal.immutableCopyOf("list", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPostInfoRes) == true) goto L8;
        return false;
    L8:
        GetPostInfoRes r6 = (GetPostInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.info, r6.info) == false) goto L21;
        if (this.like_items.equals(r6.like_items) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (this.list.equals(r6.list) == false) goto L21;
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
        PostInfo r6 = this.info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.like_items.hashCode()) * 37;
        Page r9 = this.page;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.list.hashCode();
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
        r0.info = this.info;
        r0.like_items = Internal.copyOf(this.like_items);
        r0.page = this.page;
        r0.list = Internal.copyOf(this.list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
