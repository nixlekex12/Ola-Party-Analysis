package net.ihago.space.ktv.popularity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SpaceRoomNotify extends AndroidMessage<SpaceRoomNotify, Builder> {
    public static final ProtoAdapter<SpaceRoomNotify> ADAPTER = null;
    public static final Parcelable.Creator<SpaceRoomNotify> CREATOR = null;
    public static final String DEFAULT_CID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String cid;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.space.ktv.popularity.PopAddMsg#ADAPTER", tag = 13)
    public final PopAddMsg pop_add_msg;

    @WireField(adapter = "net.ihago.space.ktv.popularity.RoomRankHeadChangeMsg#ADAPTER", tag = 14)
    public final RoomRankHeadChangeMsg room_rank_head_change_notify;

    @WireField(adapter = "net.ihago.space.ktv.popularity.StartSingMsg#ADAPTER", tag = 11)
    public final StartSingMsg sing_begin_msg;

    @WireField(adapter = "net.ihago.space.ktv.popularity.EndSingMsg#ADAPTER", tag = 12)
    public final EndSingMsg sing_end_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 2)
    public final List<Integer> uris;

    public static final class Builder extends Message.Builder<SpaceRoomNotify, Builder> {
        public String cid;
        public Header header;
        public PopAddMsg pop_add_msg;
        public RoomRankHeadChangeMsg room_rank_head_change_notify;
        public StartSingMsg sing_begin_msg;
        public EndSingMsg sing_end_msg;
        public List<Integer> uris;

        public Builder() {
            this.uris = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SpaceRoomNotify build() {
            return new SpaceRoomNotify(this.header, this.uris, this.cid, this.sing_begin_msg, this.sing_end_msg, this.pop_add_msg, this.room_rank_head_change_notify, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder pop_add_msg(PopAddMsg r1) {
            this.pop_add_msg = r1;
            return this;
        }

        public Builder room_rank_head_change_notify(RoomRankHeadChangeMsg r1) {
            this.room_rank_head_change_notify = r1;
            return this;
        }

        public Builder sing_begin_msg(StartSingMsg r1) {
            this.sing_begin_msg = r1;
            return this;
        }

        public Builder sing_end_msg(EndSingMsg r1) {
            this.sing_end_msg = r1;
            return this;
        }

        public Builder uris(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.uris = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SpaceRoomNotify> r0 = ProtoAdapter.newMessageAdapter(SpaceRoomNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SpaceRoomNotify(Header r10, List<Integer> r11, String r12, StartSingMsg r13, EndSingMsg r14, PopAddMsg r15, RoomRankHeadChangeMsg r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public SpaceRoomNotify(Header r2, List<Integer> r3, String r4, StartSingMsg r5, EndSingMsg r6, PopAddMsg r7, RoomRankHeadChangeMsg r8, ByteString r9) {
        super(ADAPTER, r9);
        this.header = r2;
        this.uris = Internal.immutableCopyOf("uris", r3);
        this.cid = r4;
        this.sing_begin_msg = r5;
        this.sing_end_msg = r6;
        this.pop_add_msg = r7;
        this.room_rank_head_change_notify = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SpaceRoomNotify) == true) goto L8;
        return false;
    L8:
        SpaceRoomNotify r6 = (SpaceRoomNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L25;
        if (this.uris.equals(r6.uris) == false) goto L25;
        if (Internal.equals(this.cid, r6.cid) == false) goto L25;
        if (Internal.equals(this.sing_begin_msg, r6.sing_begin_msg) == false) goto L25;
        if (Internal.equals(this.sing_end_msg, r6.sing_end_msg) == false) goto L25;
        if (Internal.equals(this.pop_add_msg, r6.pop_add_msg) == false) goto L25;
        if (Internal.equals(this.room_rank_head_change_notify, r6.room_rank_head_change_notify) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.uris.hashCode()) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        StartSingMsg r9 = this.sing_begin_msg;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        EndSingMsg r12 = this.sing_end_msg;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        PopAddMsg r15 = this.pop_add_msg;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        RoomRankHeadChangeMsg r18 = this.room_rank_head_change_notify;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uris = Internal.copyOf(this.uris);
        r0.cid = this.cid;
        r0.sing_begin_msg = this.sing_begin_msg;
        r0.sing_end_msg = this.sing_end_msg;
        r0.pop_add_msg = this.pop_add_msg;
        r0.room_rank_head_change_notify = this.room_rank_head_change_notify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
