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
public final class GetSongRankRes extends AndroidMessage<GetSongRankRes, Builder> {
    public static final ProtoAdapter<GetSongRankRes> ADAPTER = null;
    public static final Parcelable.Creator<GetSongRankRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.Channel#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Channel> channels;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<PostInfo> posts;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetSongRankRes, Builder> {
        public List<Channel> channels;
        public List<PostInfo> posts;
        public Result result;

        public Builder() {
            this.channels = Internal.newMutableList();
            this.posts = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSongRankRes build() {
            return new GetSongRankRes(this.result, this.channels, this.posts, super.buildUnknownFields());
        }

        public Builder channels(List<Channel> r1) {
            Internal.checkElementsNotNull(r1);
            this.channels = r1;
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
        ProtoAdapter<GetSongRankRes> r0 = ProtoAdapter.newMessageAdapter(GetSongRankRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetSongRankRes(Result r2, List<Channel> r3, List<PostInfo> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetSongRankRes(Result r2, List<Channel> r3, List<PostInfo> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.channels = Internal.immutableCopyOf("channels", r3);
        this.posts = Internal.immutableCopyOf("posts", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSongRankRes) == true) goto L8;
        return false;
    L8:
        GetSongRankRes r6 = (GetSongRankRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.channels.equals(r6.channels) == false) goto L17;
        if (this.posts.equals(r6.posts) == false) goto L17;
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
        int r4 = ((((r1 + r3) * 37) + this.channels.hashCode()) * 37) + this.posts.hashCode();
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
        r0.channels = Internal.copyOf(this.channels);
        r0.posts = Internal.copyOf(this.posts);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
