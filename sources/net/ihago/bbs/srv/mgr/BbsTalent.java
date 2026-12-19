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
public final class BbsTalent extends AndroidMessage<BbsTalent, Builder> {
    public static final ProtoAdapter<BbsTalent> ADAPTER = null;
    public static final Parcelable.Creator<BbsTalent> CREATOR = null;
    public static final Long DEFAULT_TOTAL = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.AlbumInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<AlbumInfo> album;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long total;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<BbsTalent, Builder> {
        public List<AlbumInfo> album;
        public long total;
        public long uid;

        public Builder() {
            this.album = Internal.newMutableList();
        }

        public Builder album(List<AlbumInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.album = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BbsTalent build() {
            return new BbsTalent(Long.valueOf(this.uid), this.album, Long.valueOf(this.total), super.buildUnknownFields());
        }

        public Builder total(Long r3) {
            this.total = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BbsTalent> r0 = ProtoAdapter.newMessageAdapter(BbsTalent.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_TOTAL = 0L;
    }

    public BbsTalent(Long r2, List<AlbumInfo> r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public BbsTalent(Long r2, List<AlbumInfo> r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uid = r2;
        this.album = Internal.immutableCopyOf("album", r3);
        this.total = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BbsTalent) == true) goto L8;
        return false;
    L8:
        BbsTalent r6 = (BbsTalent) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (this.album.equals(r6.album) == false) goto L17;
        if (Internal.equals(this.total, r6.total) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.album.hashCode()) * 37;
        Long r6 = this.total;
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
        r0.uid = this.uid.longValue();
        r0.album = Internal.copyOf(this.album);
        r0.total = this.total.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
