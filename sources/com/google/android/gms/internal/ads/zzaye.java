package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.util.Pair;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaye {
    private static final String zzd = "zzaye";
    protected final Context zza;
    protected boolean zzb;
    protected boolean zzc;
    private ExecutorService zze;
    private DexClassLoader zzf;
    private zzaxj zzg;
    private byte[] zzh;
    private volatile AdvertisingIdClient zzi;
    private volatile boolean zzj;
    private Future zzk;
    private final boolean zzl;
    private volatile zzaus zzm;
    private Future zzn;
    private zzawy zzo;
    private final Map zzp;
    private boolean zzq;
    private zzaxx zzr;

    static {
    }

    private zzaye(Context r3) {
        Context r0 = r3.getApplicationContext();
        if (r0 == null) goto L5;
        boolean r1 = true;
    L6:
        this.zzl = r1;
        if (r0 == null) goto L9;
        r3 = r0;
    L9:
        this.zza = r3;
        this.zzp = new HashMap();
        if (this.zzr == null) goto L12;
        return;
    L12:
        this.zzr = new zzaxx(r3);
        return;
    L5:
        r1 = false;
        goto L6
    }

    public static zzaye zzg(Context r9, String r10, String r11, boolean r12) {
        zzaye r0 = new zzaye(r9);
        r0.zze = com.yy.base.taskexecutor.hook.a.c(new zzaya(), "\u200bcom.google.android.gms.internal.ads.zzaye", "com.google.android.gms.internal.ads.zzaye#zzg");     // Catch: zzaxu -> L80
        r0.zzj = r12;     // Catch: zzaxu -> L80
        if (r12 == false) goto L6;
        r0.zzk = r0.zze.submit(new zzayb(r0));     // Catch: zzaxu -> L80
    L6:
        r0.zze.execute(new zzayd(r0));     // Catch: zzaxu -> L80
        GoogleApiAvailabilityLight r1 = GoogleApiAvailabilityLight.getInstance();     // Catch: Throwable -> L79
        if (r1.getApkVersion(r0.zza) <= 0) goto L11;
        boolean r2 = true;
    L12:
        r0.zzb = r2;     // Catch: Throwable -> L79
        if (r1.isGooglePlayServicesAvailable(r0.zza) != 0) goto L15;
        boolean r3 = true;
    L16:
        r0.zzc = r3;     // Catch: Throwable -> L79
        goto L17
    L15:
        r3 = false;
        goto L16
    L11:
        r2 = false;
    L17:
        r0.zzo(0, true);     // Catch: zzaxu -> L80
        if (zzayh.zzc() == true) goto L20;
    L24:
        zzaxj r4 = new zzaxj(null);     // Catch: zzaxu -> L80
        r0.zzg = r4;     // Catch: zzaxu -> L80
        byte[] r5 = zzavo.zzb("M2RhhRYJhjrQUa7n9jg23IBcTQvCkUFLA/9ZbQYvHFo=", false);     // Catch: IllegalArgumentException -> L72 zzaxi -> L75 zzaxu -> L80
        if (r5.length != 32) goto L71;
        byte[] r6 = new byte[16];     // Catch: IllegalArgumentException -> L72 zzaxi -> L75 zzaxu -> L80
        ByteBuffer.wrap(r5, 4, 16).get(r6);     // Catch: IllegalArgumentException -> L72 zzaxi -> L75 zzaxu -> L80
        int r7 = 0;
    L29:
        if (r7 >= 16) goto L32;
        r6[r7] = (byte) (r6[r7] ^ 68);     // Catch: IllegalArgumentException -> L72 zzaxi -> L75 zzaxu -> L80
        r7 = r7 + 1;
        goto L29
    L32:
        r0.zzh = r6;     // Catch: zzaxi -> L75 zzaxu -> L80
        File r8 = r0.zza.getCacheDir();     // Catch: NullPointerException -> L58 zzaxi -> L61 IOException -> L64 FileNotFoundException -> L67 zzaxu -> L80
        if (r8 != null) goto L40;
        r8 = r0.zza.getDir("dex", 0);     // Catch: NullPointerException -> L58 zzaxi -> L61 IOException -> L64 FileNotFoundException -> L67 zzaxu -> L80
        if (r8 != null) goto L40;
        throw new zzaxu();     // Catch: NullPointerException -> L58 zzaxi -> L61 IOException -> L64 FileNotFoundException -> L67 zzaxu -> L80
    L40:
        File r13 = new File(String.format("%s/%s.jar", new Object[]{r8, "1708042440713"}));     // Catch: NullPointerException -> L58 zzaxi -> L61 IOException -> L64 FileNotFoundException -> L67 zzaxu -> L80
        if (r13.exists() == true) goto L46;
        byte[] r14 = r0.zzg.zzb(r0.zzh, "zhNo4T+PC6pv8XehJSeVMjjLxC8v0O6dCl/S/J/6YB2/0JDRgV5GPD2MxNtm+uZZ1r87m3PxXMd7eU3Alpx36fVcp1VUnhbocfOY/k03EpoV5iHKz3pfU4t4g2nREHq8PEhIjCV22o15TrHOdzjH5/LQAWUqxf5wfKahQNM3SvcjVE4X9xhczX6er2EQb6nGR4qPkuAuy78S60oqgJWkE+bG4i1RBnmBZScO6K7M3BSZrY8Tp4nNFqFAmBABBd/Ie41hvrAXJfGJHWkQ/teHYSDSLhDI0pzQotLq/aRpH1vh7cJTnDgR287U5bTYoX6MO1MtNuFsMYVRWj4Rlbf1Z9WznzlYbPNZjCfeAu3uitESSFCsoTGCb4Ez7O/GjHjENtNiqy1n1EltH5tTbfMh4At8Mpnha32XjsOq+W3+1xVqCvJLL5jjtF2SjlGp4RJdeID4gEQ2xgTxXUgECj2fotaupAU8D33/xYwNoZKWnZ+RZSN38T2tOwrqU1UeQ1nGYbNGL+Q8AOIRwECzdLhdrNQGMnvbyGqCMRAhUS0typrJtSQjt94hwTA2tC390hT8ap3BVYcQ60uwpRthqRDyR6hF9IwmwANcjC4DG+FXliXnp8oB1JaGwMsllgcRkfxFy8oOzUzJKdS5X66gAvFMXj2nhVOb5o7x8rrzJXaDd2U75TVX2qZtpyQxnxCFmlkS6CEVinn8Y/IIVSjOJLn45iMFdxSNZCCqERLq3Xg0JrvWLQIPu9iBahrfzvAwHsOHEUJ+ywhSXPUIXi6CZ4skPDnbOy8qgaMd53c9y8GkngGeeQCOvIR6poJuT1Uc5IxWnl61H8dMmCO25A94zoAuawC+PZcjkb6bShe/y87MvsLuRe7BY7/8WI5Xkrm8wVze8aFt5Oj5CQmFMOZQFGmObWJ2wsPqxQubB5DR3edfS7zqmGX+srh9WQZbm5MmAtoNX9KAdGMmwjQ/pAO+qeoq1kt+FVJD3FJI5QChmchMFClI61XICtDooHgEfqqqMwT4rZHa/TtA8G8W9IxpGWCC6HyMBjS07tvdNmLbgt0oOhE/hVTnWUuja29MJ/y0jtuX5yGWc9eG7Dvvdt77gYrwIhRJNwFC2XPuOr1MJGstjIZpnlFKZknHnuGqZHBl3+8GspskTMOuo9tqHUKb5BhZJEgXqAKJgQHr+jjRNFS5eiacqaAOA+UIl1Ka8GxB+1Etj+BK3oPHzWq/fye+2AGXyJGLzZxLOgj4kOJ14iOeC3FJml8MoBp/4v3pUIrogOpB/hK1zpb6vONOglAx0VqfLF8gipZ9U6FIkoSplhYYp7fsIR7qNvmAIDU2N/dg3TBxmCloAp+akBKhwlASijNaP1Jxesck0RfcI7syJPqX3qRzN2zirWvI467If0K/bQ2MTp7Txpjyv39GQRFRnJkol41Icf2jh0reS6xlOKLIc47ClmXAwNptiAVub8CgC5vqLQhoRUSKaJrK/3X0hwF3Z1xanrPe+f8ZoeUXDS2J72BNVYcRGMi+d1vI27RCqdccktfYGDuFD1zUHPmcL7QG9fpKDLxO/4kDaA9FWtF2Ok1D0vBLQubO7neSH8DubDAy0J7yuRHgjGGkaelVTe0xpwfOB3mvDBcwbVnvhmIesCeuw3tjvssiGyAyC89vGdbRiY6sfv02W2XwTFC0oxdPjEIRBLJOJj4y9/ivshwciX+LmQROsMUV46jLlY0F45o34RitMnX42hntNwlBhch1it2oOBkPakczR4c4OSqKZeyfqNqOApDTWjXncPGfChcXH2oWcOuD6RKcs0jkFjuy1zmvvp0QA9WdLFMtZz0QWJZDc/tbHCiDFxDRxMFoUmRQTaGZ2Jz0NEnPgJCZxMxI+Qv6jcSgKnGACSX894gEXP2DKNZoICtvcYebspLLnK+xjZ5PF7gP06eaAHxq94QVFvR4mHP54R4qUYjgtAK2t9WeqPdzq3WwJJXnE4bUGNo+YSjteKwrRPuxlzaIZGD30OCY56FIfy2kI8ZIsJnR4oaB6QD2MTJKKisJ+bRcX2jsll4J0YGI/opRCckg0dgU+PtOcgxjpbmdQLP+OpNyoutHgZv/cLZu2wCq/uggsd+4NEra6dbClLxJ7t6FymHj2OfFIxI+9v+QyP/Kh9RJhSAtEPlJy2yIN37aySs3ZqkisH5sih8PMhPrJP3r6aPApFX1thKddTtSprtK/A8MqKGbMX7G43X0In4di1qT/D5iDqkIWLqqt6rQ6cbT8OWrd2dBa27cf1JmZaiOrPnkFtEw+ldn6LZEXkcAXrfhOa7sBHLfx5Ex0lQQgwD0p+E48qc+AWOqzAacRbbKssfca6ZGbvQePY9u5otEMw4Lx9X91vVNXX8lzKQ3uJHmMxQidyD1k7T2HbxJQ4HoJCxrLNRkhTg27/kGBt+jlKt0NJh84Jhlnd+TQJI1ZYz6d6D/Zwufg7pzgFGaHCKV+QdOHiv0Ei3KCRmneHOcYwzvw4+vHXUbhOFQE+4RgtuRWax3cGwMlEs21MhtrdEl/Zaz8+9NpVeWXUU9+qi3YqJ9cOgl6IeIAVpcioYHT0/0aDzCQDVURJ8qVV7u0GK8IGUd06DL42+c1Izk9YyiXXJ8YHqiXZ+GPk/EiXFRXuMXUmy2TimMnQYotgLdDtckpmuZuc9HlGLizV21dAKiunvr6+VLHRwrleu35B6euFPIMNUM/FSwskyqGc2vJOkQ7ugKN9OgSRGscpJXH+nGc7p8UQJzE052DwJPxs9LAp071PoYoYVJ0r/R3CJp1eeR/X3nNNOo0fHdqzFDUJQeLrEKl0/Php6vOioXrplE18rtoBdpSCjZ6JbuCcnsoJChIYvc6K25CAiP+p0pC2GZ0JvogeD7oOaQkNpcM+I6m2OJ3Wzb/5fpr4d3hQx+1u0LSg2y3tk7GOMJ7hS0zFt1/RKKk0EyezBopSCqLpmbzIaDqlQ2k9uDzaHXW8E6LgyBD5n1drPAbrGLEJnK8OAFi1tLgs/eqNYvAHQ+uRJNPlkbblTIi+GLDDTIN9EuarCH1Zkmp0+fKtiMPzaJoq3OzMrnWPmQmDiJVa3UdspJeUhBWmIpTfdGLiWsvIKo2i2zZ9EwARduRAv0hhTOfdmOtQceS8prCkFB8gQxm/RfRAbEcXRKp3GZFoAb+rlTuzPgdWBvcB4RVg9DtGvKdapuzGXi7J1Gk3EoQdcYvk3WFMUIJ0ogfGVfpYd48ZYPtrgbvAQnJ1v7bazosxJSwWSpIM/0Bs7IiCFq4yunLaylgU4WrkvcODKv7WBOdjkPAromUv7wWu1mqxggJO/0xfruYvn8Y77cC5j/z5JtKB1WSCEAR4K4KHwFS+xmjoTF0KCZnCdr00QURwUm7qBUm27fqamCMVAVdl4/3AtZU50nrWa/ya2g8yIWRS4T/nOHV80FbDgSVF/CCE/MuDrO1U03NHge614gdSH0YILhKB6rbgc14H/SkqdLDuEU/hQ4y/XFiT3HchppvlxEWcICJlKVqqpfLw/1yVHQRsrF+SuEByrpnYqaGvfnonFsrxwiUSUVdWIQRfCziVeufAUsv23pu6IINrvncpYImjycJ/lfK0Y3DNgsDKL1S1onIEruksyelGuxZt6vJU+t+gsFVVs/zSBQ8BGkKeq+rS1FeJqjZhIqKywZN3yFMrXEyfIQ/1yxeu0vQXJJWpFDb58qUyPULqbLVDrUqxvLXYvnWfV+JJulvzHIS66tpkC95WE5N2w7l5e6+VKlPvMdd28FBR2M0B0pAh3ArtjQ+07ltM20fOUA1RHK2IHutPcRh23ZHLVlV1C+KGzXkJgg8/ipoXxY6KpUNyDwk6rw3CV1qhFBfreKsLXQ5UkB1/QotA+BLcvdf9hrbAEU7wgccwGDA/Fxu2XK541VWaVL0hiJXdRms5eow9R0bGCTZJPCB6Dk/WUF7dE5CUAfOd4r7trYqw4TYxZJdeERVn/khS7LfC1i4z3EL+pU+nZVIuLC7kki0dBxXjYcas2LWnrJGhGPou1HMoVYCWMJsgqBBSFOFO8cTvZdJ4aRAvAHdRUe4x+x9UMfycYHU/cEmKLMugWanW9d2Lp77e0+8o7XTFoa4peji4dQRf5yi08FkcaiK76sf8wmHKBFf8DRgoXp0DHuV1afZjXCT6jLEh3AyvqBo6qfBdIaFMPcR7rBdOhbkDk/862Vlih1ZWSsWEg3TIJbhfG6Mq4L7p62qC7KbaTlcT6lauikY+npX9iO5drKF/Zvjj0pXHviy+vI8PTHL8vU5YsxqK+2pKdjC4jbvRuQTEg1xQPwyyWkN3lbbssQqDduCBAdHQ/hncbT1aPcM7YiqMpQef5V+tL4CF49cUv7nHUkhDeM8eynhMvF21BuGBRTDpQEJdyY1H6WpfEBdg5gtelRQLDscgphdJrTAbS/AOo+Yo0IDO20IFJ6vCxzVVU/6NqmLTeaDS4EvFhWVCWwD3AamP90dUBMf/p9l1t//1kKvTVSy4S0oGyn5T6cK2FfZZpdLDXn8/3ynFkIgKXBfRzd43zw5qq1E/GppmmAXksYeIdrYk6CeXXpwdJaAUv6X8UAStttK0YRM1JURQnxqqGxBzbMUHCpMZL7Vfy3oKOGVK0/wwfTs1JS29b9VmbSEUVSjXS5qIz1YixRlt3Fmjhmb9PTvkSnYTM2z4v4OZnkkCR2Jbqazsm6MtCEfGz3GA4l8NZOXsxPF6ol9b4KLTwvMzg/WN32awV5ln3DSTi0N60ZMcbWeWqfCEK8V82CroyyCr176NyKTjoTOKMN0OWwTc5ill92W6chFXcIVpOd+U9S6CE8kOnF3hWOjEdTORfbkJI6yyF6Of752HV+pnTEyTX77+mDoIEQIo56+9BRGbw1vDaT/oASQKjbVcD5zSgU6iBuqQT+39NwrBJqmFLKkj2VV+Z5g+7EFVUUSicyLedk3ueSgsnEAc9I/fRr7nzuVj6YYG5Hwm+tM0pW/+x+hjD6F3r9RmmeMmkZX5mtKvBFv0JdQ2UdQHh3ePrhGyYBfjVEb1MdBjoV31b84z6H6EpW1mEE4xMkKddB21+7dQr2+IQ9QnZ0YlnjFtUT9fW5KmjD6zyODUxSzdPqqeCZfwl/eM5JhhRDBtgywUfnc7itCNocUBQosYIeY+KWprAVBWDeJWFPkXuUK8sBe9No/SuGod/Dnlk9cxeBjyKntkh8vqMUZtG+E0AvNivmXdQ7zJCEgXTYi2tB9x6QQ5FKP5kAktwIPCwRLNTjZwPuIuFrDLbZ2o6j7vZdGrD2IKR5p4aESTrIUkOgjIpNGXME0C1wjHzHx+3CxoSJsGpV87mcMCD8c+NC3nlf0GWU28irZBoTf4eAFtpPKnr3q0XDa+xoK46VTm+Bm+Gzcn8lHtdvAWS8x3WYkbfQ4C/KgXz+rSswLgv8457MhrRoUya+DoaC7YK6CFUO8YrRbLuBrsuKHu+Hu6c8SwnItjpyTxbmi/PMSUrH558GbwaDsgtTonC3X7aQn+yN/hYNnIuIPg986jjBcangoUgKi6estntCnAZPiyHGn9Wts8ro+Nmdg0XD/i5DRux97QnMNAKwoLk0vE0a9FDh+UOF2Yfd8+US4eFGiVXSiDKTppuAuPpHUqzlxsY7SaJC+ducZzQuSPDyGOwUxma7YtY6dg/6+KqACIfkAczkgMJ7PieqRGJG/yV+4Sn79bAdzZ/Q1am58seF3cRlgpSKLjZaTmbiOGthakfavYrnxyvv0Q4+3gjhgW4z4ENx9irxkpP/JoEimIwZPE9czuQBRiQfe7uhXtGz1KNMGZJBS+9/mJOVBskAdBvbLZtNMMHnqaiZtT7URyGtZLjFvtZVqKTBaw7M4jwNKJXdFnACKy9Fip5RG4pMdPFAHBAyH73OFLXFLLnxc5ba9C458inDycaT8hwsNRLruui1zBmLoKO86l0+8F8E+rWtM0n7RS6qfCErWqfmLONcY2k74WiCgFbtfflFGgHhcdtsqiGnoQQXhNpBc7YePaI/KSy4VW1cCinirPbM6PpXM7F/ElCnkKE6apjzPbAiQYDsvt8B8excIknssvvLXC76OAAAGXoSPHHlR+bh37M8+VZ8/CW8Kwix6mPfOoMf5HKR+J6tveuuFRAGdTarrwac6DAx45UEtFqR44xdZhr5gUqmKzd2boC1xFhiFtctzpvIvSP0xz+Q0E26zYdCERiAYGtueVPGIR5jCPPVQgUsx+bXZ/ht/gGOr+8ttS2SY8NX9kDZl6xdCO4bI7ruKG5KgEo+HJxliHHEId+bSlrd78eslVtsfhzFERFWzQ5IVIko8WGiYDK48IAuyw6BsxejrVdqg/JK+I1M5KvkTvjCHYNvqgz8NDp17cSRK3HzPpZym3qPDvAwZdIUwh3YcuLWEdaeutlXn2AJy7rAmbSQP6B8f7Izv9/pB5/jdKLEuavo4+pOZ/d+eG8v7jh6TGgWvsl+yBjo/hdKRHJGV9qFK43lMj364/7thiNWC4Pb8vtax2B/nWyCL9yKJXYGS69f01uB9iDZvmlcrBNtatq9R5aL1eHF947DBlKMQLYqRgpEntbcBERzYfuCCVlS11zIS6fd0wF0IVoGvJZUHlweIFvdzY567bWXIpKLi5D87n1GAZziL6y8guH1Eq5RdpRqGEM1r8h5vaDffKaMYzb5Idye6demVXfet++f3Sh2e9uh1A8tic1lT8hJBOmMT13R8iQ2X1LntEqxtdfAmWUTFuYu6eIz/CVMFsDjh4kng18Dm79Ki/cnzBM8RbW+wxIjwvW47yK7cZ6fGxrXEuSNGV4Q5Xl5oBbXDXfaty6W5CJ7AFoI7d9U/393RL/iO7qlV00n03RnL91wXMV6q/CmlFEZFgTe2tZ3jGSPlvjQZWrUOWZBsuxaXPSfr8WDJergy8eGxR6eMf0HuqYIJ6hwaQQkfSgY+N6OtYIgssuVv2a8je1/zmIBZqB0i1uk2/2wbEf2eG3o+SdewE4ROpjCiNZKI290oUhX226pLWulKJwZ2HhRD5gHm+3e858TkTcjcd5f9HOowboKdWOFhp46CMvcapKOvmuvQhtDlMd1c2jm71yiBAPO+9cmvzKY25IyuQ9Q4nNuHrdm9ZZ9TdBHRngP1qFsW9n38wTaVJJHHZ5AwU2cl+GoL9xURe3evmjK59FK2isPiUPzjHdxsFy+cd9uIRl9F17h0zRb9euF21I4G68eneV8W46fi6N6iNIPvaqPd2csKqFPQ3AzF3qiCPXcUSF/N7BpqIXQIo0hKbFmRBFoIp3tHsttwkVHO8ebMmFpBCepWp+2VGMiKNT0GjXI6IdmyxdUZPuX09Azq/P0LWxK2P3ybLKP8jHHMOhDGMfC8NeUBmw4x7V0D+QQ18Tj+X+o1wYeu7019XtCy3uTN4+z9jZoL5GRhl0nigkiuggDBGC5OIJr3dqqEi0Upq2mCv7KfU5fLv7RPpY2KiBI9nFpLagAvtXmlUrihvXL+HjtZeTW4LzI42UxbtOah76yUJLt5ryWC6pmSjbvEsRrKzs5eCdUh+2vUBXQqFHXjxMcryt7tvDxy/LfcLxmYYKbZoC6MSvEAYXfpuqwQZyl6ohHshpZyTDf/sm90HU3MCDQoefesO/us2HJd/mABNNsaBm3Zdb33UVovhKvm3KJqJeVQrdKjnnXwQ5Xph4EEbXiENc5BnoYZ4v8/QSmBeUUeJ1Ksk0IbHdrrG6aE/siPqfWtfDm+gxXK4/xP40ZCrXwlozB6/G9I8sPcUogPEnHfcgSgAqtqVZG+C2EcVkQbWq+DJegmQbr2aFIxbAJUmzyp5QBaqcfHIotw/QXE7rDIznTbuAgMRrif2uPJFRFENBNhl8KzEjaL/aCFF9HZrS1lYhVVqrQ1yOoBZJqUEMOeUpsbWYIN+P//6dkaCGg2fqG1NyP8Gex2ggDFR3b5cOlGUvLAocTtnR693FGXQQDcxgJ3Oh8x4BGhZJN12P1arVeouE89oRUpIoRrZSneze6BiRzT6XYFhhVPvlg060x4v7+sjQwprj9VRuxK5gTZ1aCZ2fyzT/qkvPKCMkZNoHRnodNKIGnQrwu/HAFwlLahb2mSUnLe9UghWCCeEakNsdEBrmq/GlZx8ZUCFU7ucZzObv2NB3EBlDdSw5Zve4n0L/YkOwdFjAXLb9WrDczuBQpvOeW6dgskkijXx90/lunpMRkWg9WHjvLkZaFDhk5A3rl/8WW6IpQaLBi4GW4ftidiUE2iuP/aS2TRAYkvZA+wvnwZKox4hmVfckCvSAy/vhfSJjhFzrkd3jwjohWYeGRtXqy0K1ggE/JWGuzEtuDeX6Fty4WXa7eiBJEUhL/TaeccM3qqR67XuRGZoZJ8BTVo3sbxAyVjaS5wPr6+GeOBxFfPp/m2ajyz6/bBzewunXNvkWjPJ59Dimb0b3lPyjDVInnaQUK+LdRMXMDPugnHmgzn5BKNtIKury0tNCq2LnsdMWpLe2VJbPO+tuBBNA6BBXoPVvUltU/3nhVqbpJiYW+lhEYF4WrYJ+9y4FmSrQY8bwcUaYH3/MSRnWMScQ4UE1iyH7Hkie8ZtpDEQeQvDul3SyD5R7Bq0zltC66+8oiV4DJzNNObIgqf7BdqBN1YDEeSh3oym2UkeIpoCO5ih3BgT0e6qT4WP4c8uXJ6qUjgdcuL8UT0AgikR55tUV6W+eYpjdxCAtmLnawKITzVleQgas4denxhG39DMgiSM5TMIEWuE2McmqtjpSxzToq4AM2J0jOv7ApGHDpgKc56KlCctgFN20hIhLaB6dKb3N9gvYsTZLJogjTVlj74i2sujLJ3eVwn4pePJlonXC9GUnBd+AYExr/sf/aUm1vRuiqujyxydeGgYQJTiAVg3DCcg+4LdlbwIBMoVNRXwRiBo8yyHftAE8b4LzcobXlzFbl4MtQpU7+QEjO1Nzo/KHS/5Oo7Jg9asa/jgprL64oX+ZoHzIOxJWBAx7sTxsoCWJ6NtHoPtyhshWtSB1k8SsLNtR/DNoRTlh6qRjQ5g0rZEHhTpA1X05EImT4o145iq/BBKj6baHbgnDFf6O28o2/b+x8MWOecf9S3uzSkgAS6Jbfk2yRtofkg16SOeCUfO+ZoDp0/yhGcTdYb9HAzrMKXjzVCAQGCc1YMtzKuevD0UcM/jptuCiKRw3VzOEdGgxYwp0I44CrLbwTJw8pVz52QRMMndT+D3Gq+VdCwJXZAYf4lMbrdQYjaUoC4z12SLGGn1q1zbMeXRjHfSQzr+pmZ02XDm1zhDuUUp+XVxEGzY1lWAfSqWCnsOv/zSTJUR25XfMMOe7kzZxP291B4+zwfxPNgckV+eMHpBNLWGXtxl8W+jzFAg/UQzlRyY3oc0T4xBJuzOhZ0rQDuK2n1kUuDjTL7Bm7DW5Y9v9o+ueEF1lwuAuw176E/N8tVKAgRWjYW5Np74XWQ45gdtqFGWpViz3L2iZqLxNwDchkMgxMeuessB12xyAYDAyCwP0kbXax+LCdNiP+d2vOE3V1cuC0SsrncLW+H9Lg+ZqFwC/TBdgzMqoC/ocM9wo0jSqDkePyHjrDWpZD5Z4+mtD+xXhnVl21iTO1XAKx1BDU+djXyDxLW5a/D809aVwYfJQIDfWvfRPJEo+LmxgtGa3bcMMAfkJdXMOmANU6h5kaquHuyTQzzEYF8+aaw6fiRShYcdowmwubtrN0+WNURdhM7bqs6+NfXK+eoSLxnj2Awh7RxuuwdblDlq38bFi2P3Zbdc3YVaechSZv81K3bYDdrnGxOlYcjfN1L+YxMTG00t7JIaLYjVBe/uTZ46A+/C9+aOTWGl38yc9pF8pWpSJPa4X9zMMkBXyl3yZryerEWCsOzvZYjRPmcVnVeuKakKn9Sfl+g8fsHVY5BPQm3ExXZorwWo4T6RG4jwwnh4f8mEGzNYHLgn3p3qEl/5e/BfGkD+ZvefaYLMNUz1mcW974hm1Sa0xVE+6a3s2sYDGy4pqifcGX/kTWRIP7Nr7nA0xqXUIOQ8pZz1RrRMmIUWE1NGzQikoURwOTbBLdb7lG510ZAoQJiKMga77r68HdpwAXtq8z4GRP6OXtAqjjjBD2c20/PdD3g7UgJc1UKjrKU0bIZxL443/xyElPnjLEaLb4T31EELcPfHTpXbgLBl37jS1HikV6lD4gUrdSgdFzuxuHpRjmdBD/iNVfyqJY9tj4q7TWq1q7L2YjZHB6GQq3Q0UhRtWlTgk4K8GjuOJ2/LaxKqWTblP3O8q6ggqIIttuhowOlenoPiRxlNH5NeYC6pPnsr1gfzTuo/KSTCywE8qLBxHt4U6NgEVnR9wNPiL82kG7UMoD2/jIEEFRaQnR45uciIQsYzJBETAHBf7sTWBj9Ss8e0iJ/j5gznovttIkpXQEENHUj7uTuJ8yFynkIWR3AHfZXsBAdpZOXqn9XzffJwkTDv866f2y962YFm+bDErmko5eHINg7UmeHXPMcR+oYWy9C2J959K4x0Lz6JVmEG9IdgIx6WDC+osFB4F9yMHSR/GOHHNOxUXduxGM8NKqOzZPccKIgzXt8FClYsHtaSvB8dH3LJpWDcyeKbvAc5P7mCead7zW39e65IOvv++UDDCIs9Evn7HX7VoXDGLdlLuSraSQmF4w3SB0j/LhFpVdrUa84Rgm1dKhs8I458ue/QYFA4lVcIT9tJ5S5JtpKoSWiqgrqCismIf4iIxJgNj5tlgusUTbAs+QqnDRzH8fq/9YAyywfstUUGBBSeSOdbCzJFv3eK0b6n5gqfxB5D8gv5uWGZcJjTxzHKoWs88YwXPm7+iRMLWsuVydxtYGWj20aiaZbVKVzx0+mAkcyKXa6eHlNSKFfKPgulEYEXwJjjKQjaYajtnpjDtvfaD9ZEnM0nMnEfKhnve0MUgnxf+K5fHmprQnch2nqFifLMCuyzIXTCKT0g57FF2UzgmMJ3iRSutiXfDf5Mz6ZD9oZ7/Vp6hcJc6S5afw5bwqotZcPQ0/I0hkDGsnqqx5TXReWOjYA63ONdTHYKzZvpeMgkwnZ2PCGy4vwNbNCButNiYyfyuVR3kDFhds2KBVdOddAoVmh4VVIbUUFoXq6Q8wvZjwgp8M0CIKdgOfAqhF9Kmjrm1b8LjPMON2DE4DREB+19oTtkbtsJm3nq3KbghHNg0XtGr9exGYA8eI66ubbzIXG5X9XBG+VKOlDiHQFcPbWDdeO/uV2OdOCvFm31IZFUczX36qvrjKS45mn306uMM5MoHdPhPWe1TFwAgbyDtOBM8yWPDzcNDTzb7FE1zlaShQ6h0Xi+J/g/v+S29xuvYPRMA1BRbuIFCyTPcQaL8R1G1p22sSC0Zm0SaCXLFMQZa35urHme1zqqpG74mlGpMDhw60vCu3iRdlwO83dkjWwh0LGFJXo82lODWE4vpFbsonjDiXqbcdDjxT1/i41dB1AFilCrUsI/RRaxr5br+UPDEwpcqTxKY7hyD2mXYv/Vm+aqBscZB0PapsDN6wrVYcXeplNlzI6G69jmaqirItp27huh6iBrXjxi03K+KiyIIBtjeWvEsgWdihxkkCKYSsVj5WsaP9O681Vb4bhWIVZFlBZwPZOb1sHLoCcgA6xpM/5K+8el03ZfJcK8GoPwVjWqHZ5tWiElfAf9TeEacYKOEN4yk56hCojBifrOrYoQX4Vgtq1OUgQtSbKXnnJisLoPKYDZV0b2bfPbOeKZsyJPxE2pYMICtz4oj+2/qash8r1PnwskNtDcOM5SdZ7PP2mQ/zvGFpf6XayfptiSArVlstAIVLNFSFGjVLl3j1zbUdJSojPTcVduy2vr71rQvR9uBNgBctZqnpztJsD91zbgxjgUv8XFfYNfKRppSHLhlYgHijonwPhiC6inGWDWSFPpjaXVcXhRMLLaJozy1xokr1kV5ux7K+PV18BU182c/0Sxrt9Ig34ykCg08BDK9PxMDYdvA+UxWSOpjpc22zQ2CZMQxC58W50j2hURpCwjcrgBzIdZVii7fQefwgNaJ+eUfG5vb1R/JAVcdVfUnZaNzmhfWN3l5d5M8NemO6Je23jR/mGE+Tj8AHnpenL1cNL+YWi9s2Db+JzXDjDyGsU8Uaz0uCTUbbR4Hhqq2ce44BpbC+8JQ2CY1B61Qm2DDC5FYMUiZgMMIgQZsoXXwZm2qcpig2FLVuGfSCYl3DM3KLy6BT12ITZz7y5ZJSpmKwzPx/A6mYHwpiP+komDHtkX3U9vGww9n10zWnd0bao661y0Csev28mF0halEG/m/j23GKCzB9m0JEg4O2AWvWtsuu678hUch4cOBqoAhizamW0qxg6bDh/ryCfIDSHKluvntD8bauJ/zkJuvfy5wvTMJ7VIFUhzXpVmvuDSZo1QOs85pTR7f94bzLLW9w6pAuVt0Afys0YLcdPMjJtYZS8WWWapRjDkjlgpMa/+jc1aCMOmio1p+YBFwpmQKTU3UYD1KaA12lzDItoDO4/TtopoiOZaf99PT+qx97nB10wQJoeDoyINuDJGorkKwsyVrz61f+AtBr6qWJgakaDFJgVI0JD4GJZHt1ejBMtHhYQrS4w/j03pFNDbJCsw8YBoPgxpl3zLL7QLreEES2+EWKM3nykNRgsV+6m88Lu3P3W6oITttSjLjjijIX94oEHqiavJHP1ruCRbCD6aC0Xv5sQeSDW3xKz70t/aeRCDzbZt4On1xxgzOAlys4CgENZGa8mjUCXwaVzFIqTAA2KOFs/ndBfR1xg/SLfFKxzwv3523KB+Pz3OutxOVs0Pmklk3ddnFz9BWDwfBkzBhFDoDBE9DTuHi1KPULkZFwJx9Ac7meQpfG7rJvQ8jAFYnEHj8aPbS9RUDP9whudO48el/Ol4F9iMU2EdIengfTFAjjxj3+bGwbIOZxWraCwwBlLwmMWpWJaey/T6RO9APkF6JURG88cOzSviEKr91CpRHRA8pKCeTWOQJQ5cjNkIV1q4BeRyJVNPDIuwdxMV7ryjGrXyvny+W8xEIuUnZZuNnM0QnwUxBh5sXASS1pZy5ZtjZ+BkfNIHWj04pFj5i6IQWoH2sFvaugKw6lrPic7zohxc5BzsFfrZbbhykYNiNeHaKwMz8xGQAQwWAHES2HJTKcqLE9AANBtegLBJ8CsuKKqY5z1HlE3SR39pd2bfd9vXnHJQJz8GWhDxlB6ojASfUNYptiVYbR73LjKLxUNAaq3D6UGx+bWd6Py3/R+pXYrAjbJk6XraIC2rOl4nyLh2WNno3MNjang1Q6RZ/ToJB2WjTX4UThPzwel7AfMjUeWBu3xboPuBYpc3EnZwJy6zPKwgsCXB7Oiy/AUF4QNj4rU405IrAJvJnv3Mc9PcxfGy6iO75TCEFJK+qJofypyYJK5+VtKl6UH1r3emGEkh+8yBRQeNL5JL0xSmLkZjLzEr9CA5GTaVwfDtr0ce8c6Lxs/nZKoI6UceNrt143YLFUr29LCSZfWWf/qOkcK2xS3WHY6echx9lK0Pz5qN4J5r0vaRRY2N0byGd7ncOBRpRpTPeCaMiD3n4vGRBX9wGBxS1ufrGFZY0hvPQ/uQ5S5mCj++NU6dH/68IS1ecChleXbsbmLykk4qwLFUmECqe3sPDXH4GKqxuc7Pa8pjvdlk6DEhLU8VBVFB/BZlVg2Did0wEPHH9r2olvAF8+lrDi6P4bUPlXj7y8pCIBHtAGWDxo1w0yq/qKncJcfffzEnhwa4/xsflQdcMDQCxqf55N730ErAxoJS6tCNzcWCfFVQswaQQapOt3VdonhH+kISGP6Uods6lj10pbMdcxixPc9YB/UIdXrN2RhnoH8ESOKQ1bz8pwsi2ZT5S4riA7JTv7ftg7gv/E4gjuXzTnDPozKXXq3C6vBCMUsgsmoB8TFoSF4wpODBq6bakY70sEZ7P7vBDpf2MgeW43+QHXn6aGm0358FjkwLfMWFSEMdPCVzoDH+RqSy70cRSSb9vhF6Tavwy4ZRTdqISWziY+cBE80xrgscug9/cjtnp6bYhmcrSbjxZuDBveewGz66O8ssJLWtP04mEZ5leTMRiZVXF0y/H7p7b/dHMoEVfsSgm2Tavx0qo9HoGdp91f4XY4ZqwuxEsSuPWe3JhK8690IQXrA2fPunkCqS0MOmASvjZW6IwlMWwV7cLjG+ZBgReq4N6dNppFppH3jht4m/Xg5hI0EuXhzgb+3yjO9mIiFU6KwjYQ");     // Catch: NullPointerException -> L58 zzaxi -> L61 IOException -> L64 FileNotFoundException -> L67 zzaxu -> L80
        r13.createNewFile();     // Catch: NullPointerException -> L58 zzaxi -> L61 IOException -> L64 FileNotFoundException -> L67 zzaxu -> L80
        FileOutputStream r15 = new FileOutputStream(r13);     // Catch: NullPointerException -> L58 zzaxi -> L61 IOException -> L64 FileNotFoundException -> L67 zzaxu -> L80
        if (Build.VERSION.SDK_INT < 33) goto L45;
        r13.setReadOnly();     // Catch: NullPointerException -> L58 zzaxi -> L61 IOException -> L64 FileNotFoundException -> L67 zzaxu -> L80
    L45:
        r15.write(r14, 0, r14.length);     // Catch: NullPointerException -> L58 zzaxi -> L61 IOException -> L64 FileNotFoundException -> L67 zzaxu -> L80
        r15.close();     // Catch: NullPointerException -> L58 zzaxi -> L61 IOException -> L64 FileNotFoundException -> L67 zzaxu -> L80
    L46:
        r0.zzx(r8, "1708042440713");     // Catch: NullPointerException -> L58 zzaxi -> L61 IOException -> L64 FileNotFoundException -> L67 zzaxu -> L80
        r0.zzf = new DexClassLoader(r13.getAbsolutePath(), r8.getAbsolutePath(), null, r0.zza.getClassLoader());     // Catch: Throwable -> L51 SecurityException -> L53
        zzy(r13);     // Catch: NullPointerException -> L58 zzaxi -> L61 IOException -> L64 FileNotFoundException -> L67 zzaxu -> L80
        r0.zzw(r8, "1708042440713");     // Catch: NullPointerException -> L58 zzaxi -> L61 IOException -> L64 FileNotFoundException -> L67 zzaxu -> L80
        zzz(String.format("%s/%s.dex", new Object[]{r8, "1708042440713"}));     // Catch: NullPointerException -> L58 zzaxi -> L61 IOException -> L64 FileNotFoundException -> L67 zzaxu -> L80
        r0.zzo = new zzawy(r0);     // Catch: zzaxu -> L80
        r0.zzq = true;     // Catch: zzaxu -> L80
        goto L78
    L51:
        th = move-exception;
        zzy(r13);     // Catch: NullPointerException -> L58 zzaxi -> L61 IOException -> L64 FileNotFoundException -> L67 zzaxu -> L80
        r0.zzw(r8, "1708042440713");     // Catch: NullPointerException -> L58 zzaxi -> L61 IOException -> L64 FileNotFoundException -> L67 zzaxu -> L80
        zzz(String.format("%s/%s.dex", new Object[]{r8, "1708042440713"}));     // Catch: NullPointerException -> L58 zzaxi -> L61 IOException -> L64 FileNotFoundException -> L67 zzaxu -> L80
        throw th;     // Catch: NullPointerException -> L58 zzaxi -> L61 IOException -> L64 FileNotFoundException -> L67 zzaxu -> L80
    L53:
        e = move-exception;
        throw new zzaxu(e);     // Catch: Throwable -> L51
    L61:
        e = move-exception;
        throw new zzaxu(e);     // Catch: zzaxu -> L80
    L58:
        e = move-exception;
        throw new zzaxu(e);     // Catch: zzaxu -> L80
    L67:
        e = move-exception;
        throw new zzaxu(e);     // Catch: zzaxu -> L80
    L64:
        e = move-exception;
        throw new zzaxu(e);     // Catch: zzaxu -> L80
    L71:
        throw new zzaxi(r4);     // Catch: IllegalArgumentException -> L72 zzaxi -> L75 zzaxu -> L80
    L75:
        e = move-exception;
        throw new zzaxu(e);     // Catch: zzaxu -> L80
    L72:
        e = move-exception;
        throw new zzaxi(r4, e);     // Catch: zzaxi -> L75 zzaxu -> L80
    L20:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzdm)).booleanValue() == false) goto L24;
        throw new IllegalStateException("Task Context initialization must not be called from the UI thread.");     // Catch: zzaxu -> L80
    L78:
        return r0;
    }

    static /* bridge */ /* synthetic */ void zzm(zzaye r0, zzaus r1) {
        r0.zzm = r1;
    }

    static /* bridge */ /* synthetic */ void zzn(zzaye r0) {
        r0.zzv();
    }

    private final void zzv() {
    L8:
        this.zzi = null;
        return;
    L3:
        if (this.zzi == null) goto L5;
        return;
    L5:
        if (this.zzl == false) goto L13;
        AdvertisingIdClient r0 = new AdvertisingIdClient(this.zza);     // Catch: Throwable -> L8
        r0.start();     // Catch: Throwable -> L8
        this.zzi = r0;     // Catch: Throwable -> L8
        return;
    }

    private final void zzw(File r11, String r12) {
        File r0 = new File(String.format("%s/%s.tmp", new Object[]{r11, "1708042440713"}));
        if (r0.exists() == true) goto L76;
        File r2 = new File(String.format("%s/%s.dex", new Object[]{r11, "1708042440713"}));
        if (r2.exists() == false) goto L74;
        long r6 = r2.length();
        if (r6 <= 0) goto L75;
        byte[] r13 = new byte[(int) r6];
        FileInputStream r1 = null;
        FileInputStream r4 = new FileInputStream(r2);     // Catch: Throwable -> L30 Throwable -> L40
    L25:
        th = move-exception;
        Throwable th = th;
        FileOutputStream r14 = null;
    L27:
        r1 = r4;
    L32:
        if (r1 != null) goto L66;
    L36:
        if (r14 != null) goto L56;
    L38:
        zzy(r2);
        throw th;
    L56:
        r14.close();     // Catch: IOException -> L51
        goto L38
    L66:
        r1.close();     // Catch: IOException -> L35
    L28:
        r14 = null;
    L29:
        r1 = r4;
    L41:
        if (r1 != null) goto L62;
    L45:
        if (r14 != null) goto L54;
    L47:
        zzy(r2);
        return;
    L54:
        r14.close();     // Catch: IOException -> L52
        goto L47
    L62:
        r1.close();     // Catch: IOException -> L44
        goto L45
    L12:
        if (r4.read(r13) <= 0) goto L60;
        System.out.print("test");     // Catch: Throwable -> L25 Throwable -> L28 Throwable -> L28 Throwable -> L28
        System.out.print("test");     // Catch: Throwable -> L25 Throwable -> L28 Throwable -> L28 Throwable -> L28
        System.out.print("test");     // Catch: Throwable -> L25 Throwable -> L28 Throwable -> L28 Throwable -> L28
        zzauv r15 = zzauw.zza();     // Catch: Throwable -> L25 Throwable -> L28 Throwable -> L28 Throwable -> L28
        byte[] r7 = Build.VERSION.SDK.getBytes();     // Catch: Throwable -> L25 Throwable -> L28 Throwable -> L28 Throwable -> L28
        zzhac r8 = zzhac.zzb;     // Catch: Throwable -> L25 Throwable -> L28 Throwable -> L28 Throwable -> L28
        r15.zzc(zzhac.zzv(r7, 0, r7.length));     // Catch: Throwable -> L25 Throwable -> L28 Throwable -> L28 Throwable -> L28
        byte[] r5 = "1708042440713".getBytes();     // Catch: Throwable -> L25 Throwable -> L28 Throwable -> L28 Throwable -> L28
        r15.zzd(zzhac.zzv(r5, 0, r5.length));     // Catch: Throwable -> L25 Throwable -> L28 Throwable -> L28 Throwable -> L28
        byte[] r16 = this.zzg.zza(this.zzh, r13).getBytes();     // Catch: Throwable -> L25 Throwable -> L28 Throwable -> L28 Throwable -> L28
        r15.zza(zzhac.zzv(r16, 0, r16.length));     // Catch: Throwable -> L25 Throwable -> L28 Throwable -> L28 Throwable -> L28
        byte[] r17 = zzavs.zzf(r16);     // Catch: Throwable -> L25 Throwable -> L28 Throwable -> L28 Throwable -> L28
        r15.zzb(zzhac.zzv(r17, 0, r17.length));     // Catch: Throwable -> L25 Throwable -> L28 Throwable -> L28 Throwable -> L28
        r0.createNewFile();     // Catch: Throwable -> L25 Throwable -> L28 Throwable -> L28 Throwable -> L28
        r14 = new FileOutputStream(r0);     // Catch: Throwable -> L25 Throwable -> L28 Throwable -> L28 Throwable -> L28
    L72:
        byte[] r18 = ((zzauw) r15.zzbn()).zzaV();     // Catch: Throwable -> L22 Throwable -> L24
        r14.write(r18, 0, r18.length);     // Catch: Throwable -> L22 Throwable -> L24
        r14.close();     // Catch: Throwable -> L22 Throwable -> L24
        r4.close();     // Catch: IOException -> L49
    L58:
        r14.close();     // Catch: IOException -> L50
    L20:
        zzy(r2);
        return;
    L22:
        th = th;
        goto L27
    L60:
        r4.close();     // Catch: IOException -> L53
    L14:
        zzy(r2);
        return;
    L40:
        r14 = null;
    L30:
        th = move-exception;
        th = th;
        r14 = null;
        goto L32
    L75:
        return;
    L74:
        return;
    }

    private final boolean zzx(File r10, String r11) {
        File r12 = new File(String.format("%s/%s.tmp", new Object[]{r10, "1708042440713"}));
        if (r12.exists() == true) goto L5;
        return false;
    L5:
        File r1 = new File(String.format("%s/%s.dex", new Object[]{r10, "1708042440713"}));
        if (r1.exists() == true) goto L60;
        FileInputStream r13 = null;
        long r5 = r12.length();     // Catch: Throwable -> L44 Throwable -> L53
        if (r5 > 0) goto L12;
        zzy(r12);     // Catch: Throwable -> L44 Throwable -> L53
        return false;
    L12:
        byte[] r0 = new byte[(int) r5];     // Catch: Throwable -> L44 Throwable -> L53
        FileInputStream r6 = new FileInputStream(r12);     // Catch: Throwable -> L44 Throwable -> L53
    L42:
        FileOutputStream r2 = null;
    L43:
        r13 = r6;
    L54:
        if (r13 != null) goto L68;
    L58:
        if (r2 == null) goto L60;
        r2.close();     // Catch: IOException -> L67
        goto L60
    L68:
        r13.close();     // Catch: IOException -> L57
    L39:
        th = th;
        r2 = null;
    L41:
        r13 = r6;
    L46:
        if (r13 != null) goto L79;
    L50:
        if (r2 == null) goto L91;
        r2.close();     // Catch: IOException -> L64
        throw th;
    L92:
        throw th;
    L91:
        throw th;
    L79:
        r13.close();     // Catch: IOException -> L49
        goto L50
    L14:
        if (r6.read(r0) > 0) goto L83;
        zzy(r12);     // Catch: Throwable -> L39 Throwable -> L42
        r6.close();     // Catch: IOException -> L61
    L17:
        return false;
    L83:
        zzauw r3 = zzauw.zzd(r0, zzhay.zza());     // Catch: NullPointerException -> L37 Throwable -> L39 Throwable -> L42 Throwable -> L42 Throwable -> L42
        if ("1708042440713".equals(new String(r3.zzh().zzB())) == true) goto L22;
    L34:
        zzy(r12);     // Catch: Throwable -> L39 Throwable -> L42 Throwable -> L42 Throwable -> L42
        r6.close();     // Catch: IOException -> L65
    L36:
        return false;
    L22:
        if (Arrays.equals(r3.zzf().zzB(), zzavs.zzf(r3.zze().zzB())) == false) goto L34;
        if (Arrays.equals(r3.zzg().zzB(), Build.VERSION.SDK.getBytes()) == false) goto L34;
        byte[] r14 = this.zzg.zzb(this.zzh, new String(r3.zze().zzB()));     // Catch: Throwable -> L39 Throwable -> L42 Throwable -> L42 Throwable -> L42
        r1.createNewFile();     // Catch: Throwable -> L39 Throwable -> L42 Throwable -> L42 Throwable -> L42
        r2 = new FileOutputStream(r1);     // Catch: Throwable -> L39 Throwable -> L42 Throwable -> L42 Throwable -> L42
        r2.write(r14, 0, r14.length);     // Catch: Throwable -> L31 Throwable -> L33
        r6.close();     // Catch: IOException -> L62
    L77:
        r2.close();     // Catch: IOException -> L63
    L30:
        return true;
    L31:
        th = move-exception;
        th = th;
    L37:
        r6.close();     // Catch: IOException -> L66
    L38:
        return false;
    L53:
        r2 = null;
    L44:
        th = th;
        r2 = null;
    L60:
        return false;
    }

    private static final void zzy(File r1) {
        if (r1.exists() == true) goto L5;
        return;
    L5:
        r1.delete();
    }

    private static final void zzz(String r1) {
        zzy(new File(r1));
    }

    public final int zza() {
        if (this.zzo != null) goto L5;
        return Integer.MIN_VALUE;
    L5:
        return zzawy.zzd();
    }

    public final Context zzb() {
        return this.zza;
    }

    public final zzaus zzc() {
        return this.zzm;
    }

    public final zzawy zzd() {
        return this.zzo;
    }

    public final zzaxj zze() {
        return this.zzg;
    }

    final zzaxx zzf() {
        return this.zzr;
    }

    public final AdvertisingIdClient zzh() {
        if (this.zzj == true) goto L6;
        return null;
    L6:
        if (this.zzi != null) goto L15;
        Future r0 = this.zzk;
        if (r0 == null) goto L15;
        r0.get(2000, TimeUnit.MILLISECONDS);     // Catch: TimeoutException -> L13 Throwable -> L16
        this.zzk = null;     // Catch: TimeoutException -> L13 Throwable -> L16
    L13:
        this.zzk.cancel(true);
    L15:
        return this.zzi;
    }

    public final DexClassLoader zzi() {
        return this.zzf;
    }

    public final Method zzj(String r2, String r3) {
        Pair r0 = new Pair(r2, r3);
        zzazr r4 = (zzazr) this.zzp.get(r0);
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.zza();
    }

    public final ExecutorService zzk() {
        return this.zze;
    }

    public final Future zzl() {
        return this.zzn;
    }

    @VisibleForTesting
    final void zzo(int r3, boolean r4) {
        if (this.zzc == false) goto L10;
        Future<?> r5 = this.zze.submit(new zzayc(this, r3, true));
        if (r3 != 0) goto L9;
        this.zzn = r5;
        return;
    L9:
        return;
    }

    public final boolean zzp() {
        return this.zzc;
    }

    public final boolean zzq() {
        return this.zzb;
    }

    public final boolean zzr() {
        return this.zzq;
    }

    public final boolean zzs() {
        return this.zzr.zza();
    }

    public final boolean zzt(String r4, String r5, Class... r6) {
        Pair r0 = new Pair(r4, r5);
        if (this.zzp.containsKey(r0) == true) goto L6;
        this.zzp.put(r0, new zzazr(this, r4, r5, r6));
        return true;
    L6:
        return false;
    }

    public final byte[] zzu() {
        return this.zzh;
    }
}
