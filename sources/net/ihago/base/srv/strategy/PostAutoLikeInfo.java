package net.ihago.base.srv.strategy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PostAutoLikeInfo extends AndroidMessage<PostAutoLikeInfo, Builder> {
    public static final ProtoAdapter<PostAutoLikeInfo> ADAPTER = null;
    public static final Parcelable.Creator<PostAutoLikeInfo> CREATOR = null;
    public static final String DEFAULT_POST_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String post_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<PostAutoLikeInfo, Builder> {
        public String post_id;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PostAutoLikeInfo build() {
            return new PostAutoLikeInfo(this.post_id, this.uids, super.buildUnknownFields());
        }

        public Builder post_id(String r1) {
            this.post_id = r1;
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PostAutoLikeInfo> r0 = ProtoAdapter.newMessageAdapter(PostAutoLikeInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public PostAutoLikeInfo(String r2, List<Long> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public PostAutoLikeInfo(String r2, List<Long> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.post_id = r2;
        this.uids = Internal.immutableCopyOf("uids", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PostAutoLikeInfo) == true) goto L8;
        return false;
    L8:
        PostAutoLikeInfo r6 = (PostAutoLikeInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.post_id, r6.post_id) == false) goto L15;
        if (this.uids.equals(r6.uids) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.post_id;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.uids.hashCode();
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
        r0.post_id = this.post_id;
        r0.uids = Internal.copyOf(this.uids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
