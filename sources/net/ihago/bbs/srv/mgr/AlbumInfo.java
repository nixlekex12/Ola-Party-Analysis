package net.ihago.bbs.srv.mgr;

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
    public static final Long DEFAULT_CTIME = null;
    public static final String DEFAULT_POST_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long ctime;

    @WireField(adapter = "net.ihago.bbs.srv.entity.PostSection#ADAPTER", tag = 2)
    public final PostSection media;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String post_id;

    public static final class Builder extends Message.Builder<AlbumInfo, Builder> {
        public long ctime;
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
            return new AlbumInfo(this.post_id, this.media, Long.valueOf(this.ctime), super.buildUnknownFields());
        }

        public Builder ctime(Long r3) {
            this.ctime = r3.longValue();
            return this;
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
        DEFAULT_CTIME = 0L;
    }

    public AlbumInfo(String r2, PostSection r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public AlbumInfo(String r2, PostSection r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.post_id = r2;
        this.media = r3;
        this.ctime = r4;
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
    L17:
        return false;
    L11:
        if (Internal.equals(this.post_id, r6.post_id) == false) goto L17;
        if (Internal.equals(this.media, r6.media) == false) goto L17;
        if (Internal.equals(this.ctime, r6.ctime) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.post_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        PostSection r6 = this.media;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.ctime;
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
        r0.post_id = this.post_id;
        r0.media = this.media;
        r0.ctime = this.ctime.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
