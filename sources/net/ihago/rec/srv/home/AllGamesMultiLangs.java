package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AllGamesMultiLangs extends AndroidMessage<AllGamesMultiLangs, Builder> {
    public static final ProtoAdapter<AllGamesMultiLangs> ADAPTER = null;
    public static final Parcelable.Creator<AllGamesMultiLangs> CREATOR = null;
    public static final String DEFAULT_LANG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> gid_with_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String lang;

    public static final class Builder extends Message.Builder<AllGamesMultiLangs, Builder> {
        public List<String> gid_with_name;
        public String lang;

        public Builder() {
            this.gid_with_name = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AllGamesMultiLangs build() {
            return new AllGamesMultiLangs(this.lang, this.gid_with_name, super.buildUnknownFields());
        }

        public Builder gid_with_name(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gid_with_name = r1;
            return this;
        }

        public Builder lang(String r1) {
            this.lang = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AllGamesMultiLangs> r0 = ProtoAdapter.newMessageAdapter(AllGamesMultiLangs.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AllGamesMultiLangs(String r2, List<String> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public AllGamesMultiLangs(String r2, List<String> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.lang = r2;
        this.gid_with_name = Internal.immutableCopyOf("gid_with_name", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AllGamesMultiLangs) == true) goto L8;
        return false;
    L8:
        AllGamesMultiLangs r6 = (AllGamesMultiLangs) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.lang, r6.lang) == false) goto L15;
        if (this.gid_with_name.equals(r6.gid_with_name) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.lang;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.gid_with_name.hashCode();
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
        r0.lang = this.lang;
        r0.gid_with_name = Internal.copyOf(this.gid_with_name);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
