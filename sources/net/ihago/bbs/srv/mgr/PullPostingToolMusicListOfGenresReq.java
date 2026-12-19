package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PullPostingToolMusicListOfGenresReq extends AndroidMessage<PullPostingToolMusicListOfGenresReq, Builder> {
    public static final ProtoAdapter<PullPostingToolMusicListOfGenresReq> ADAPTER = null;
    public static final Parcelable.Creator<PullPostingToolMusicListOfGenresReq> CREATOR = null;
    public static final String DEFAULT_MUSIC_TYPE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String music_type;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    public static final class Builder extends Message.Builder<PullPostingToolMusicListOfGenresReq, Builder> {
        public String music_type;
        public Page page;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullPostingToolMusicListOfGenresReq build() {
            return new PullPostingToolMusicListOfGenresReq(this.music_type, this.page, super.buildUnknownFields());
        }

        public Builder music_type(String r1) {
            this.music_type = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PullPostingToolMusicListOfGenresReq> r0 = ProtoAdapter.newMessageAdapter(PullPostingToolMusicListOfGenresReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public PullPostingToolMusicListOfGenresReq(String r2, Page r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public PullPostingToolMusicListOfGenresReq(String r2, Page r3, ByteString r4) {
        super(ADAPTER, r4);
        this.music_type = r2;
        this.page = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullPostingToolMusicListOfGenresReq) == true) goto L8;
        return false;
    L8:
        PullPostingToolMusicListOfGenresReq r6 = (PullPostingToolMusicListOfGenresReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.music_type, r6.music_type) == false) goto L15;
        if (Internal.equals(this.page, r6.page) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.music_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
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
        r0.music_type = this.music_type;
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
