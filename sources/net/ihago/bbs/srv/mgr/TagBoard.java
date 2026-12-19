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
public final class TagBoard extends AndroidMessage<TagBoard, Builder> {
    public static final ProtoAdapter<TagBoard> ADAPTER = null;
    public static final Parcelable.Creator<TagBoard> CREATOR = null;
    public static final Integer DEFAULT_DELTA = null;
    public static final Integer DEFAULT_MY_RANK = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer delta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer my_rank;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.BoardUser#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<BoardUser> rank_list;

    public static final class Builder extends Message.Builder<TagBoard, Builder> {
        public int delta;
        public int my_rank;
        public List<BoardUser> rank_list;

        public Builder() {
            this.rank_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TagBoard build() {
            return new TagBoard(Integer.valueOf(this.my_rank), Integer.valueOf(this.delta), this.rank_list, super.buildUnknownFields());
        }

        public Builder delta(Integer r1) {
            this.delta = r1.intValue();
            return this;
        }

        public Builder my_rank(Integer r1) {
            this.my_rank = r1.intValue();
            return this;
        }

        public Builder rank_list(List<BoardUser> r1) {
            Internal.checkElementsNotNull(r1);
            this.rank_list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TagBoard> r0 = ProtoAdapter.newMessageAdapter(TagBoard.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MY_RANK = 0;
        DEFAULT_DELTA = 0;
    }

    public TagBoard(Integer r2, Integer r3, List<BoardUser> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public TagBoard(Integer r2, Integer r3, List<BoardUser> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.my_rank = r2;
        this.delta = r3;
        this.rank_list = Internal.immutableCopyOf("rank_list", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TagBoard) == true) goto L8;
        return false;
    L8:
        TagBoard r6 = (TagBoard) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.my_rank, r6.my_rank) == false) goto L17;
        if (Internal.equals(this.delta, r6.delta) == false) goto L17;
        if (this.rank_list.equals(r6.rank_list) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.my_rank;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.delta;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.rank_list.hashCode();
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
        r0.my_rank = this.my_rank.intValue();
        r0.delta = this.delta.intValue();
        r0.rank_list = Internal.copyOf(this.rank_list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
