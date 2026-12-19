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
public final class CityTab extends AndroidMessage<CityTab, Builder> {
    public static final ProtoAdapter<CityTab> ADAPTER = null;
    public static final Parcelable.Creator<CityTab> CREATOR = null;
    public static final String DEFAULT_CITY = "";
    public static final Long DEFAULT_MISC = null;
    public static final Long DEFAULT_TOTAL_POSTS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String city;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.CityUser#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<CityUser> city_users;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long misc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long total_posts;

    public static final class Builder extends Message.Builder<CityTab, Builder> {
        public String city;
        public List<CityUser> city_users;
        public long misc;
        public long total_posts;

        public Builder() {
            this.city_users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CityTab build() {
            return new CityTab(this.city, this.city_users, Long.valueOf(this.total_posts), Long.valueOf(this.misc), super.buildUnknownFields());
        }

        public Builder city(String r1) {
            this.city = r1;
            return this;
        }

        public Builder city_users(List<CityUser> r1) {
            Internal.checkElementsNotNull(r1);
            this.city_users = r1;
            return this;
        }

        public Builder misc(Long r3) {
            this.misc = r3.longValue();
            return this;
        }

        public Builder total_posts(Long r3) {
            this.total_posts = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CityTab> r0 = ProtoAdapter.newMessageAdapter(CityTab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOTAL_POSTS = 0L;
        DEFAULT_MISC = 0L;
    }

    public CityTab(String r7, List<CityUser> r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public CityTab(String r2, List<CityUser> r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.city = r2;
        this.city_users = Internal.immutableCopyOf("city_users", r3);
        this.total_posts = r4;
        this.misc = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CityTab) == true) goto L8;
        return false;
    L8:
        CityTab r6 = (CityTab) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.city, r6.city) == false) goto L19;
        if (this.city_users.equals(r6.city_users) == false) goto L19;
        if (Internal.equals(this.total_posts, r6.total_posts) == false) goto L19;
        if (Internal.equals(this.misc, r6.misc) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.city;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.city_users.hashCode()) * 37;
        Long r6 = this.total_posts;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.misc;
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
        r0.city = this.city;
        r0.city_users = Internal.copyOf(this.city_users);
        r0.total_posts = this.total_posts.longValue();
        r0.misc = this.misc.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
