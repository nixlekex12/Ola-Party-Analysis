package net.ihago.base.srv.strategy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.bbs.srv.entity.PostSection;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class AlbumInfo extends AndroidMessage<AlbumInfo, Builder> {
    public static final ProtoAdapter<AlbumInfo> ADAPTER = null;
    public static final Parcelable.Creator<AlbumInfo> CREATOR = null;
    public static final String DEFAULT_POST_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.entity.PostSection#ADAPTER", tag = 2)
    public final PostSection media;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String post_id;

    public static final class Builder extends Message.Builder<AlbumInfo, Builder> {
        public PostSection media;
        public String post_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AlbumInfo build() {
            return new AlbumInfo(this.post_id, this.media, super.buildUnknownFields());
        }

        public Builder media(PostSection r1) {
            this.media = r1;
            return this;
        }

        public Builder post_id(String r1) {
            this.post_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AlbumInfo> r0 = ProtoAdapter.newMessageAdapter(AlbumInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AlbumInfo(String r2, PostSection r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public AlbumInfo(String r2, PostSection r3, ByteString r4) {
        super(ADAPTER, r4);
        this.post_id = r2;
        this.media = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AlbumInfo) == true) goto L8;
        return false;
    L8:
        AlbumInfo r6 = (AlbumInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.post_id, r6.post_id) == false) goto L15;
        if (Internal.equals(this.media, r6.media) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.post_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        PostSection r6 = this.media;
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
        r0.post_id = this.post_id;
        r0.media = this.media;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
