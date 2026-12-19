package com.yy.hiyo.channel.component.channellist.content.viewmodel;

import androidx.lifecycle.t;
import com.yy.architecture.b;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class AcrossRecommendViewModel extends CommonContentViewModel {

    @NotNull
    public static final a f = null;

    @NotNull
    private final t<b<List<?>>> c;

    @NotNull
    private final t<String> d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public AcrossRecommendViewModel() {
        this.c = new t();
        this.d = new t();
    }
}
