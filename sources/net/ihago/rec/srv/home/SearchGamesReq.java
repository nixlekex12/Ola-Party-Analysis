package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SearchGamesReq extends AndroidMessage<SearchGamesReq, Builder> {
    public static final ProtoAdapter<SearchGamesReq> ADAPTER = null;
    public static final Parcelable.Creator<SearchGamesReq> CREATOR = null;
    public static final String DEFAULT_KEYWORDS = "";
    public static final Integer DEFAULT_SEARCHGAMETYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String keyWords;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer searchGameType;

    public static final class Builder extends Message.Builder<SearchGamesReq, Builder> {
        public String keyWords;
        public Page page;
        public int searchGameType;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SearchGamesReq build() {
            return new SearchGamesReq(this.keyWords, this.page, Integer.valueOf(this.searchGameType), super.buildUnknownFields());
        }

        public Builder keyWords(String r1) {
            this.keyWords = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder searchGameType(Integer r1) {
            this.searchGameType = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SearchGamesReq> r0 = ProtoAdapter.newMessageAdapter(SearchGamesReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEARCHGAMETYPE = 0;
    }

    public SearchGamesReq(String r2, Page r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public SearchGamesReq(String r2, Page r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.keyWords = r2;
        this.page = r3;
        this.searchGameType = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SearchGamesReq) == true) goto L8;
        return false;
    L8:
        SearchGamesReq r6 = (SearchGamesReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.keyWords, r6.keyWords) == false) goto L17;
        if (Internal.equals(this.page, r6.page) == false) goto L17;
        if (Internal.equals(this.searchGameType, r6.searchGameType) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.keyWords;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.searchGameType;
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
        r0.keyWords = this.keyWords;
        r0.page = this.page;
        r0.searchGameType = this.searchGameType.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
