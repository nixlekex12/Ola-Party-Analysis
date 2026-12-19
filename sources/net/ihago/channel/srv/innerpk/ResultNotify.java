package net.ihago.channel.srv.innerpk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ResultNotify extends AndroidMessage<ResultNotify, Builder> {
    public static final ProtoAdapter<ResultNotify> ADAPTER = null;
    public static final Parcelable.Creator<ResultNotify> CREATOR = null;
    public static final String DEFAULT_PK_ID = "";
    public static final Long DEFAULT_SECONDS = null;
    public static final Integer DEFAULT_WIN_TEAM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.innerpk.RankItem#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<RankItem> contri_ranks;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String pk_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer win_team;

    public static final class Builder extends Message.Builder<ResultNotify, Builder> {
        public List<RankItem> contri_ranks;
        public String pk_id;
        public long seconds;
        public int win_team;

        public Builder() {
            this.contri_ranks = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ResultNotify build() {
            return new ResultNotify(this.pk_id, Long.valueOf(this.seconds), Integer.valueOf(this.win_team), this.contri_ranks, super.buildUnknownFields());
        }

        public Builder contri_ranks(List<RankItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.contri_ranks = r1;
            return this;
        }

        public Builder pk_id(String r1) {
            this.pk_id = r1;
            return this;
        }

        public Builder seconds(Long r3) {
            this.seconds = r3.longValue();
            return this;
        }

        public Builder win_team(Integer r1) {
            this.win_team = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ResultNotify> r0 = ProtoAdapter.newMessageAdapter(ResultNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SECONDS = 0L;
        DEFAULT_WIN_TEAM = 0;
    }

    public ResultNotify(String r7, Long r8, Integer r9, List<RankItem> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ResultNotify(String r2, Long r3, Integer r4, List<RankItem> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.pk_id = r2;
        this.seconds = r3;
        this.win_team = r4;
        this.contri_ranks = Internal.immutableCopyOf("contri_ranks", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ResultNotify) == true) goto L8;
        return false;
    L8:
        ResultNotify r6 = (ResultNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.pk_id, r6.pk_id) == false) goto L19;
        if (Internal.equals(this.seconds, r6.seconds) == false) goto L19;
        if (Internal.equals(this.win_team, r6.win_team) == false) goto L19;
        if (this.contri_ranks.equals(r6.contri_ranks) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.pk_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.seconds;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.win_team;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.contri_ranks.hashCode();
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
        r0.pk_id = this.pk_id;
        r0.seconds = this.seconds.longValue();
        r0.win_team = this.win_team.intValue();
        r0.contri_ranks = Internal.copyOf(this.contri_ranks);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
