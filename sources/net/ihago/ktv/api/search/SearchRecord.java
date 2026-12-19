package net.ihago.ktv.api.search;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SearchRecord extends AndroidMessage<SearchRecord, Builder> {
    public static final ProtoAdapter<SearchRecord> ADAPTER = null;
    public static final Parcelable.Creator<SearchRecord> CREATOR = null;
    public static final Long DEFAULT_REQUEST_COUNT = null;
    public static final Double DEFAULT_SCORE = null;
    public static final Long DEFAULT_SINGO_ACPID = null;
    public static final Long DEFAULT_WEIGHT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long request_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 2)
    public final Double score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long singo_acpid;

    @WireField(adapter = "net.ihago.ktv.api.search.Song#ADAPTER", tag = 1)
    public final Song song;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long weight;

    public static final class Builder extends Message.Builder<SearchRecord, Builder> {
        public long request_count;
        public double score;
        public long singo_acpid;
        public Song song;
        public long weight;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SearchRecord build() {
            return new SearchRecord(this.song, Double.valueOf(this.score), Long.valueOf(this.request_count), Long.valueOf(this.weight), Long.valueOf(this.singo_acpid), super.buildUnknownFields());
        }

        public Builder request_count(Long r3) {
            this.request_count = r3.longValue();
            return this;
        }

        public Builder score(Double r3) {
            this.score = r3.doubleValue();
            return this;
        }

        public Builder singo_acpid(Long r3) {
            this.singo_acpid = r3.longValue();
            return this;
        }

        public Builder song(Song r1) {
            this.song = r1;
            return this;
        }

        public Builder weight(Long r3) {
            this.weight = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SearchRecord> r0 = ProtoAdapter.newMessageAdapter(SearchRecord.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SCORE = Double.valueOf(0.0d);
        DEFAULT_REQUEST_COUNT = 0L;
        DEFAULT_WEIGHT = 0L;
        DEFAULT_SINGO_ACPID = 0L;
    }

    public SearchRecord(Song r8, Double r9, Long r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public SearchRecord(Song r2, Double r3, Long r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.song = r2;
        this.score = r3;
        this.request_count = r4;
        this.weight = r5;
        this.singo_acpid = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SearchRecord) == true) goto L8;
        return false;
    L8:
        SearchRecord r6 = (SearchRecord) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.song, r6.song) == false) goto L21;
        if (Internal.equals(this.score, r6.score) == false) goto L21;
        if (Internal.equals(this.request_count, r6.request_count) == false) goto L21;
        if (Internal.equals(this.weight, r6.weight) == false) goto L21;
        if (Internal.equals(this.singo_acpid, r6.singo_acpid) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Song r2 = this.song;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Double r6 = this.score;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.request_count;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.weight;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.singo_acpid;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.song = this.song;
        r0.score = this.score.doubleValue();
        r0.request_count = this.request_count.longValue();
        r0.weight = this.weight.longValue();
        r0.singo_acpid = this.singo_acpid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
