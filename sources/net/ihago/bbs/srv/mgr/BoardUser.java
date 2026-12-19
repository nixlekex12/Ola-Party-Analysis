package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class BoardUser extends AndroidMessage<BoardUser, Builder> {
    public static final ProtoAdapter<BoardUser> ADAPTER = null;
    public static final Parcelable.Creator<BoardUser> CREATOR = null;
    public static final Integer DEFAULT_RANK = null;
    public static final Integer DEFAULT_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.AlbumInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<AlbumInfo> list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer score;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo user;

    public static final class Builder extends Message.Builder<BoardUser, Builder> {
        public List<AlbumInfo> list;
        public int rank;
        public int score;
        public UserInfo user;

        public Builder() {
            this.list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BoardUser build() {
            return new BoardUser(this.user, Integer.valueOf(this.rank), Integer.valueOf(this.score), this.list, super.buildUnknownFields());
        }

        public Builder list(List<AlbumInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder rank(Integer r1) {
            this.rank = r1.intValue();
            return this;
        }

        public Builder score(Integer r1) {
            this.score = r1.intValue();
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BoardUser> r0 = ProtoAdapter.newMessageAdapter(BoardUser.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RANK = 0;
        DEFAULT_SCORE = 0;
    }

    public BoardUser(UserInfo r7, Integer r8, Integer r9, List<AlbumInfo> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public BoardUser(UserInfo r2, Integer r3, Integer r4, List<AlbumInfo> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.user = r2;
        this.rank = r3;
        this.score = r4;
        this.list = Internal.immutableCopyOf("list", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BoardUser) == true) goto L8;
        return false;
    L8:
        BoardUser r6 = (BoardUser) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.user, r6.user) == false) goto L19;
        if (Internal.equals(this.rank, r6.rank) == false) goto L19;
        if (Internal.equals(this.score, r6.score) == false) goto L19;
        if (this.list.equals(r6.list) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.rank;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.score;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.list.hashCode();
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
        r0.user = this.user;
        r0.rank = this.rank.intValue();
        r0.score = this.score.intValue();
        r0.list = Internal.copyOf(this.list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
