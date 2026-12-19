package net.ihago.ktv.api.search;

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
public final class Get3DSongListRes extends AndroidMessage<Get3DSongListRes, Builder> {
    public static final ProtoAdapter<Get3DSongListRes> ADAPTER = null;
    public static final Parcelable.Creator<Get3DSongListRes> CREATOR = null;
    public static final String DEFAULT_CURSOR = "";
    public static final Boolean DEFAULT_HAS_NEXT = null;
    public static final Long DEFAULT_NEAREST_SONG_UNIX = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean has_next;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long nearest_song_unix;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.ktv.api.search.ItemRecord#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<ItemRecord> song_lists;

    public static final class Builder extends Message.Builder<Get3DSongListRes, Builder> {
        public String cursor;
        public boolean has_next;
        public long nearest_song_unix;
        public Result result;
        public List<ItemRecord> song_lists;

        public Builder() {
            this.song_lists = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Get3DSongListRes build() {
            return new Get3DSongListRes(this.result, this.cursor, this.song_lists, Boolean.valueOf(this.has_next), Long.valueOf(this.nearest_song_unix), super.buildUnknownFields());
        }

        public Builder cursor(String r1) {
            this.cursor = r1;
            return this;
        }

        public Builder has_next(Boolean r1) {
            this.has_next = r1.booleanValue();
            return this;
        }

        public Builder nearest_song_unix(Long r3) {
            this.nearest_song_unix = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder song_lists(List<ItemRecord> r1) {
            Internal.checkElementsNotNull(r1);
            this.song_lists = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Get3DSongListRes> r0 = ProtoAdapter.newMessageAdapter(Get3DSongListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HAS_NEXT = Boolean.FALSE;
        DEFAULT_NEAREST_SONG_UNIX = 0L;
    }

    public Get3DSongListRes(Result r8, String r9, List<ItemRecord> r10, Boolean r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public Get3DSongListRes(Result r2, String r3, List<ItemRecord> r4, Boolean r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.cursor = r3;
        this.song_lists = Internal.immutableCopyOf("song_lists", r4);
        this.has_next = r5;
        this.nearest_song_unix = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Get3DSongListRes) == true) goto L8;
        return false;
    L8:
        Get3DSongListRes r6 = (Get3DSongListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.cursor, r6.cursor) == false) goto L21;
        if (this.song_lists.equals(r6.song_lists) == false) goto L21;
        if (Internal.equals(this.has_next, r6.has_next) == false) goto L21;
        if (Internal.equals(this.nearest_song_unix, r6.nearest_song_unix) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cursor;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.song_lists.hashCode()) * 37;
        Boolean r9 = this.has_next;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.nearest_song_unix;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.cursor = this.cursor;
        r0.song_lists = Internal.copyOf(this.song_lists);
        r0.has_next = this.has_next.booleanValue();
        r0.nearest_song_unix = this.nearest_song_unix.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
