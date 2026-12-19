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
public final class GetAlbumInfoRes extends AndroidMessage<GetAlbumInfoRes, Builder> {
    public static final ProtoAdapter<GetAlbumInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetAlbumInfoRes> CREATOR = null;
    public static final Long DEFAULT_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.AlbumInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<AlbumInfo> album;

    @WireField(adapter = "common.Page#ADAPTER", tag = 12)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long total;

    public static final class Builder extends Message.Builder<GetAlbumInfoRes, Builder> {
        public List<AlbumInfo> album;
        public Page page;
        public Result result;
        public long total;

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
        public GetAlbumInfoRes build() {
            return new GetAlbumInfoRes(this.result, this.album, Long.valueOf(this.total), this.page, super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder total(Long r3) {
            this.total = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetAlbumInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetAlbumInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOTAL = 0L;
    }

    public GetAlbumInfoRes(Result r7, List<AlbumInfo> r8, Long r9, Page r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetAlbumInfoRes(Result r2, List<AlbumInfo> r3, Long r4, Page r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.album = Internal.immutableCopyOf("album", r3);
        this.total = r4;
        this.page = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAlbumInfoRes) == true) goto L8;
        return false;
    L8:
        GetAlbumInfoRes r6 = (GetAlbumInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.album.equals(r6.album) == false) goto L19;
        if (Internal.equals(this.total, r6.total) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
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
        int r5 = (((r1 + r4) * 37) + this.album.hashCode()) * 37;
        Long r6 = this.total;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Page r9 = this.page;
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
        r0.album = Internal.copyOf(this.album);
        r0.total = this.total.longValue();
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
