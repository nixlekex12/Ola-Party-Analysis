package net.ihago.room.srv.micup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetSongLibTypeRes extends AndroidMessage<GetSongLibTypeRes, Builder> {
    public static final ProtoAdapter<GetSongLibTypeRes> ADAPTER = null;
    public static final Parcelable.Creator<GetSongLibTypeRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.micup.SongLibTypeInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<SongLibTypeInfo> list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result res;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 10)
    public final List<Long> song_lib_ids;

    public static final class Builder extends Message.Builder<GetSongLibTypeRes, Builder> {
        public List<SongLibTypeInfo> list;
        public Result res;
        public List<Long> song_lib_ids;

        public Builder() {
            this.song_lib_ids = Internal.newMutableList();
            this.list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSongLibTypeRes build() {
            return new GetSongLibTypeRes(this.res, this.song_lib_ids, this.list, super.buildUnknownFields());
        }

        public Builder list(List<SongLibTypeInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder res(Result r1) {
            this.res = r1;
            return this;
        }

        public Builder song_lib_ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.song_lib_ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetSongLibTypeRes> r0 = ProtoAdapter.newMessageAdapter(GetSongLibTypeRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetSongLibTypeRes(Result r2, List<Long> r3, List<SongLibTypeInfo> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetSongLibTypeRes(Result r2, List<Long> r3, List<SongLibTypeInfo> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.res = r2;
        this.song_lib_ids = Internal.immutableCopyOf("song_lib_ids", r3);
        this.list = Internal.immutableCopyOf("list", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSongLibTypeRes) == true) goto L8;
        return false;
    L8:
        GetSongLibTypeRes r6 = (GetSongLibTypeRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.res, r6.res) == false) goto L17;
        if (this.song_lib_ids.equals(r6.song_lib_ids) == false) goto L17;
        if (this.list.equals(r6.list) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.res;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.song_lib_ids.hashCode()) * 37) + this.list.hashCode();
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
        r0.res = this.res;
        r0.song_lib_ids = Internal.copyOf(this.song_lib_ids);
        r0.list = Internal.copyOf(this.list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
