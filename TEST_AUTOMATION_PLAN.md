# Finosauras Flutter – Complete Test Automation Setup Plan

**Version:** 2.0  
**Target:** Production-grade enterprise test setup  
**Coverage target:** 80% (enforced in CI)  
**Axon:** Used for cross-check; flutter_v3_ui indexed separately (axon_flutter). Dart not yet supported by Axon, so symbol queries will populate once Dart support is added.

---

# 1. Project Analysis

## 1.1 Detected Architecture & Patterns

| Aspect | Implementation |
|--------|----------------|
| **Architecture** | **Clean Architecture** (Domain → Application → Infrastructure → Presentation) |
| **State management** | **BLoC** (flutter_bloc) – events/states with freezed |
| **Navigation** | **AutoRoute** (declarative, code-generated routes; `routes.dart` + `routes.gr.dart`) |
| **Dependency injection** | **GetIt** (service locator in `lib/locator.dart`) |
| **API layer** | **Dio** via `HttpService`; datasources call REST; `AuthInterceptor` for token |
| **Repository pattern** | **Yes** – domain interfaces (`I*Repository`), infrastructure implementations |
| **Functional error handling** | **dartz** – `Either<ApiFailure, T>` across repositories |
| **Immutability / codegen** | **freezed** (entities, events, states, DTOs), **json_serializable** |

## 1.2 Folder Structure

```
lib/
├── application/          # BLoC layer (use cases)
│   ├── auth_bloc.dart, auth_event.dart, auth_state.dart
│   ├── sign_in/
│   ├── home/
│   ├── trade/ (+ trade_bookmark)
│   ├── market/ (market_trade_bloc, market_trade_tab_bloc, market_social_tab_bloc, market_news_tab_bloc, filter_bloc, stock_recommendations, video_popup)
│   ├── search/, news/, notification/, alert/
│   ├── advisor/ (+ sebi_advisor, influencer_advisor, advisor_bookmark)
│   ├── sector sentiment/
│   ├── outer/, support/, filter/, language/
│   ├── user_bloc/, deep_link/
├── domain/               # Entities & repository contracts
│   ├── auth/, home/, trade/, market/, search/, news/, notification/, alert/, bookmark/, sector_sentiment/, outer/, filter/
│   └── core/             # failures, value objects, errors
├── infrastructure/       # Data sources & repository implementations
│   ├── auth/, home/, trade/, market/, search/, news/, notification/, alert/, bookmark/, sector_sentiment/, advisor/, filter/, outer/
│   └── core/             # http, firebase, socket, storage, mixpanel
├── presentation/         # UI (routes, pages, auth, splash, home, trade, market, news, opinion, sector_sentiment, advisors, search, profile, alert, notifications, support, account, chat, demat, core, theme)
├── config.dart, locator.dart, multi_bloc_provider.dart, myApp.dart
```

---

## 1.3 All Screens (Presentation)

| # | Screen | Route / Class | File |
|---|--------|----------------|------|
| 1 | SplashScreen | SplashScreenRoute | presentation/splash/splash_page.dart |
| 2 | OnboardingScreen | OnboardingScreenRoute | presentation/splash/onboarding_screen.dart |
| 3 | FeaturesOnboardingScreen | FeaturesOnboardingScreenRoute | presentation/splash/features_onboarding_screen.dart |
| 4 | LoginScreen | LoginScreenRoute | presentation/auth/login_screen.dart |
| 5 | OTPVerificationScreen | OTPVerificationScreenRoute | presentation/auth/common/otp_verification_screen.dart |
| 6 | ProfileSetupScreen | ProfileSetupScreenRoute | presentation/auth/signup/profile_setup_screen.dart |
| 7 | AccountCreatedScreen | AccountCreatedScreenRoute | presentation/auth/signup/account_created.dart |
| 8 | MainScreen | MainScreenRoute | presentation/pages/view/main_page.dart |
| 9 | HomeScreen | HomeScreenRoute | presentation/home/home_screen.dart |
| 10 | TradeScreen | TradeScreenRoute | presentation/trade/trade_screen.dart |
| 11 | MarketScreen | MarketScreenRoute | presentation/market/view/market_screen.dart |
| 12 | MarketTabsScreen | MarketTabsScreenRoute | presentation/market/view/markets_live_trades.dart |
| 13 | StockDetailsScreen | StockDetailsScreenRoute | presentation/market/view/stock_details_screen.dart |
| 14 | StockRecommendationsScreen | StockRecommendationsScreenRoute | presentation/market/view/stock_recommendations_screen.dart |
| 15 | NewsScreen | NewsScreenRoute | presentation/news/news_screen.dart |
| 16 | OpinionScreen | OpinionScreenRoute | presentation/opinion/opinion_screen.dart |
| 17 | AdvisorsScreen | AdvisorsScreenRoute | presentation/advisors/view/advisors_screen.dart |
| 18 | AdvisorsDetailsScreen | AdvisorsDetailsScreenRoute | presentation/advisors/view/advisors_details_screen.dart |
| 19 | LiveCloseTradeScreen | LiveCloseTradeScreenRoute | presentation/advisors/view/widgets/live_close_trade_screen.dart |
| 20 | SectorSentimentScreen | SectorSentimentScreenRoute | presentation/sector_sentiment/sector_sentiment_screen.dart |
| 21 | SectorSentimentDetailsScreen | SectorSentimentDetailsScreenRoute | presentation/sector_sentiment/sector_sentiment_details_screen.dart |
| 22 | SearchScreen | SearchScreenRoute | presentation/search/search.dart |
| 23 | SearchStockScreen | SearchStockScreenRoute | presentation/search/search_stock.dart |
| 24 | NewsSearchScreen | NewsSearchScreenRoute | presentation/search/news_search.dart |
| 25 | PlaceOrderScreen | PlaceOrderScreenRoute | presentation/chat/view/place_order.dart |
| 26 | AskAiDetailsChatPage | AskAiDetailsChatPageRoute | presentation/chat/view/ask_ai_details_chat.dart |
| 27 | NotificationPage | NotificationPageRoute | presentation/notifications/notiifcation_screen.dart |
| 28 | AlertSettingsScreen | AlertSettingsScreenRoute | presentation/alert/alert_settings_screen.dart |
| 29 | CreateCustomAlertScreen | CreateCustomAlertScreenRoute | presentation/alert/create_custom_alert.dart |
| 30 | ProfileScreen | ProfileScreenRoute | presentation/profile/profile_screen.dart |
| 31 | EditProfileTab | EditProfileTabRoute | presentation/profile/edit_profile_tab.dart |
| 32 | AccountScreen | AccountScreenRoute | presentation/account/view/account_screen.dart |
| 33 | SupportScreen | SupportScreenRoute | presentation/support/support_screen.dart |
| 34 | WebViewScreen | WebViewScreenRoute | presentation/demat/view/webview_screen.dart |
| 35 | PdfViewScreen | PdfViewScreenRoute | presentation/core/pdf_view_screen.dart |
| 36 | WrapperPage | WrapperPageRoute | presentation/routes/wrapper_page.dart |
| 37 | DeepLinkRedirectPage | DeepLinkRedirectPageRoute | presentation/routes/deeplink_page.dart |
| 38 | DisclaimerScreen | DisclaimerScreenRoute | presentation/pages/disclaimer/disclaimer_screen.dart |
| 39 | AssumptionsScreen | AssumptionsScreenRoute | presentation/pages/assumptions/assumptions_screen.dart |
| 40 | FAQScreen | (dialog) | presentation/pages/faqs/faqs_screen.dart |

## 1.4 All Widgets (Notable)

- **Core:** CustomAppBar, CustomGuestAppBar, CustomDrawer, AdaptiveScaffoldCustom, TestWrapper (test)
- **Trade/Market:** Stock card, LiveTradeCard, SectorLiveTradeCard, build_filter_widget, filters_widget, tabs_widget, active_trade_section, close_trade_section, metric_card_widget, top_card_widget, price_target_widget, analysis_tab_widget, indicators_tab_widget, news_tab_widget, social_tab_widget, options_tab_widget, targets_tab_widget, trades_tab_widget
- **Profile:** ProfileTabsComponent, UserProfileComponent, SecurityComponent, PersonalInformationComponent, chat_tab, profile_tab, profile_menu_widget, name_text_field, email_text_field, phone_number_text_field, age_text_field, gender_selection_section, investor_periods_section, risk_appetite_section, trading_category_section
- **Sector:** sector_card
- **Home:** ShareChannelWidgetHomeScreen
- **Trade details:** trade_deatils_bottomsheet, build_count_data

## 1.5 All Services (Infrastructure)

| Service | Purpose | Location |
|---------|--------|----------|
| HttpService | Dio HTTP client (Config baseUrl) | infrastructure/core/http/http.dart |
| AuthInterceptor | Attaches auth token | infrastructure/core/http/interceptor/auth_interceptor.dart |
| StorageService | Local key-value | utils/storage_service.dart |
| SecureStorage | Flutter secure storage | infrastructure/core/secure_storage.dart |
| IntroStorage | Intro seen flag | infrastructure/core/intro_storage.dart |
| SocketService | Real-time (socket_io_client) | infrastructure/core/socket/socket.dart |
| PushNotificationService | FCM, notification routing | infrastructure/core/firebase/push_notification_service.dart |
| FirebaseAnalyticsService | Analytics | infrastructure/core/firebase/firebase_analytics_service.dart |
| MixpanelService | Mixpanel tracking | infrastructure/core/mixpanel/mixpanel_service.dart |
| MixpanelRepository | Implements IMixpanelRepository | infrastructure/core/mixpanel/repository/mixpanel_repository.dart |
| PosthogRepository | PostHog | infrastructure/core/posthog/posthog_repository.dart |
| ImeiService | Device identifier | infrastructure/core/imei_service.dart |
| Config | Base URL, timeouts, feature flags | config.dart |

## 1.6 All Models / Entities (Domain)

- **Auth:** Auth, UserDetails, support_entities, signup_firebase
- **Home:** HomeRecommendationEntity, CmpEntity, HomeRecommendationResponseEntity, TrendingRecommendationEntity, TrendingRecommendationResponseEntity, TrendingNewsEntity, TrendingNewsResponseEntity, TrendingSectorEntity, TrendingSectorResponseEntity
- **Trade:** TradeEntity, TradeDetailsEntity, TradeAlertEntity, CountDataEntity, TrendingCountEntity
- **Market:** Market, StockDetails, StockOverview, Sector, MarketBanner, MarketData, BannerEntity, BannerVideoEntity, StockTradeRecommendation, StockPeriodData, StockTradeCount, StockTradeCountSummary
- **Search:** SearchEntity (and result types)
- **News:** NewsEntity
- **Notification:** NotificationEntity
- **Alert:** AlertEntity, AlertDetails
- **Bookmark:** BookmarkEntity
- **Sector sentiment:** SectorSentimentEntity, SectorSentimentDetailsEntity
- **Filter:** Filter entities
- **Core:** ApiFailure, ListCountEntity, value objects (MobileNumber, EmailAddress, etc.)

## 1.7 All API Calls (Infrastructure Datasources)

| Datasource | Endpoints (representative) |
|------------|----------------------------|
| HomeDatasource | GET v3/home/category/recommendation, v3/home/trending/recommendation, v3/home/news/recommendation, v3/home/sector/recommendation, v3/home/period/recommendation |
| SignupSigninRequestDatasource | POST app/auth/initialize, GET app/v1/user, verify OTP, update user (FormData) |
| AuthRemoteDataSource | Token validation, logout |
| TradeDatasource | Trade list, details, count, alerts (v3/*) |
| MarketRemoteDatasource | GET v3/getLiveDataForMarket, v3/getLiveDataForMarketIndex, stock details, filters, etc. |
| SearchDatasource | Search API |
| NewsDatasource | News list |
| NotificationDatasource | Notifications |
| AlertRemoteDatasource | Alerts CRUD |
| BookmarkDatasource | Bookmark APIs |
| SectorSentimentDatasource | Sector sentiment list/details |
| AdvisorDatasource | Advisors list/details |
| FilterDatasource | Filter options |
| OuterDatasource | Outer (guest) search |

## 1.8 All Business Logic Classes (BLoC)

- AuthBloc, SignInBloc, UserBloc
- HomeBloc
- TradeBloc, TradeBookmarkBloc
- MarketTradeBloc, MarketTradeTabBloc, MarketSocialTabBloc, MarketNewsTabBloc, MarketAnalysisTabBloc, FilterBloc (market), StockRecommendationsBloc, VideoPopupBloc
- SearchBloc, OuterBloc
- NewsBloc, MarketNewsTabBloc
- NotificationBloc
- AlertBloc
- AdvisorBloc, SebiAdvisorBloc, InfluencerAdvisorBloc, AdvisorBookmarkBloc
- SectorSentimentBloc
- SupportBloc
- FilterBloc
- LanguageBloc
- DeepLinkBloc

## 1.9 Screen → Logic → API → Model Map

| Screen | Logic (BLoC) | Repository / API | Model |
|--------|--------------|------------------|--------|
| SplashScreen | AuthBloc | IAuthRepository (tokenValid, getNotIntroSeen) | Auth |
| LoginScreen | SignInBloc | IAuthRepository (signInWithPhone) | Auth, UserDetails |
| OTPVerificationScreen | SignInBloc | IAuthRepository (verifyOTP), ISignUpRepository | UserDetails |
| ProfileSetupScreen | SignInBloc | ISignUpRepository (updateUserDetails) | UserDetails |
| MainScreen | TradeBloc, AuthBloc | TradeRepository (fetchCountData) | CountDataEntity |
| HomeScreen | HomeBloc, MarketTradeBloc | IHomeRepository, MarketRepository (fetchIndex) | HomeRecommendationEntity, Trending*, Market |
| TradeScreen | TradeBloc, TradeBookmarkBloc | TradeRepository, BookmarkRepository, SocketService | TradeEntity, CountDataEntity, BookmarkEntity |
| MarketScreen / MarketTabsScreen / StockDetailsScreen | MarketTradeBloc, MarketTradeTabBloc, MarketSocialTabBloc, MarketNewsTabBloc | MarketRepository, NewsRepository, SocketService | Market, StockDetails, Sector |
| StockRecommendationsScreen | StockRecommendationsBloc | MarketRepository | StockTradeRecommendation |
| NewsScreen | NewsBloc | NewsRepository | NewsEntity |
| OpinionScreen | SectorSentimentBloc | SectorSentimentRepository | SectorSentimentEntity |
| AdvisorsScreen / AdvisorsDetailsScreen | AdvisorBloc, SebiAdvisorBloc, InfluencerAdvisorBloc | AdvisorRepository, BookmarkRepository | Advisor entities |
| SectorSentimentScreen / SectorSentimentDetailsScreen | SectorSentimentBloc | SectorSentimentRepository | SectorSentimentEntity, SectorSentimentDetailsEntity |
| SearchScreen | SearchBloc | SearchRepository → SearchDatasource | SearchEntity |
| NotificationPage | NotificationBloc | NotificationRepository | NotificationEntity |
| AlertSettingsScreen / CreateCustomAlertScreen | AlertBloc | IAlertRepository → AlertRepository → AlertRemoteDatasource | AlertEntity, AlertDetails |
| ProfileScreen / EditProfileTab | UserBloc | SignupRepository (update user, share link) | UserDetails |
| AccountScreen | AuthBloc, UserBloc | AuthRepository, SignupRepository | Auth, UserDetails |
| SupportScreen | SupportBloc | (started with mobile) | Support entities |

---

# 2. Test Strategy Design

## 2.1 Complete Testing Strategy

- **Unit tests:** BLoC event handlers, repository methods, use cases, value objects. Fast, no Flutter. Mock repositories/datasources.
- **Widget tests:** Screens and widgets with mocked BLoC or repository. Use BlocProvider.value with stub state; pump with TestWrapper.
- **Integration tests:** Full app or main user flows (splash → login → main → home) with optional mocked HTTP. Use integration_test package.
- **Golden tests:** Optional for design-system widgets; use golden_toolkit if UI-heavy and pixel-perfect regression is required.
- **Mocking strategy:** Mock I*Repository and datasources with mocktail; stub return values (Right(entity) / Left(ApiFailure)); use fake_data.dart for entities.
- **Coverage targets:** Overall 80% (CI enforced); Domain + Application 85%+; Infrastructure critical paths 75%+; Presentation critical screens 70%+.

## 2.2 Tool Recommendations & Why

| Tool | Purpose | Why |
|------|--------|-----|
| **flutter_test** | All tests | SDK default; testWidgets, pump, find, expect. |
| **mocktail** | Mocks | Null-safe, no codegen; when/thenAnswer for async. Prefer over mockito for new code. |
| **integration_test** | E2E flows | Official package; runs on device/simulator. |
| **patrol** (optional) | Native automation, permissions | Use when native dialogs/permissions or faster E2E is needed. |
| **golden_toolkit** (optional) | Golden (pixel) tests | Use for strict UI regression (e.g. design system). |

---

# 3. Test Folder Structure

```
test/
├── unit/
│   ├── application/           # BLoC tests (auth_bloc_test, sign_in_bloc_test, home_bloc_test, trade_bloc_test, ...)
│   ├── domain/                # Value objects, validators
│   └── infrastructure/        # Repository tests (home_repository_test, auth_repository_test, ...)
├── widget/
│   └── presentation/
│       ├── auth/              # login_screen_test.dart
│       ├── home/              # home_screen_test.dart
│       └── core/              # custom_app_bar_test.dart, ...
├── integration/               # (optional subfolder for non-integration_test package)
├── mocks/                     # mock_home_repository, mock_auth_repository, mock_trade_repository, mock_http_service, mock_market_trade_bloc, mock_sign_in_dependencies, mock_home_datasource
├── fixtures/
│   ├── json/                  # home_category_recommendation.json, auth_user_details.json, ...
│   └── entities/
└── test_utils/
    ├── pump_app.dart
    ├── test_wrapper.dart
    ├── mock_locator.dart
    ├── test_constants.dart
    └── fake_data.dart
```

**What goes where:** unit/application = BLoC tests; unit/infrastructure = repository tests with mock datasource; widget = screen/widget tests with mock BLoC; mocks = mocktail mocks; fixtures = JSON and entity builders; test_utils = pumpApp, TestWrapper, constants, fake data.

---

# 4. Generated Test Code (Full Files)

Existing files (production-ready):

- **Unit:** `test/unit/application/home_bloc_test.dart`, `test/unit/application/auth_bloc_test.dart`, `test/unit/infrastructure/home_repository_test.dart`
- **Widget:** `test/widget/presentation/home/home_screen_test.dart`, `test/widget/presentation/auth/login_screen_test.dart`
- **Integration:** `integration_test/app_test.dart` (placeholder); expand to pump real app or key flow when test Config/mocks are in place.

Example **SignInBloc unit test** (add as `test/unit/application/sign_in_bloc_test.dart`):

```dart
import 'package:dartz/dartz.dart';
import 'package:finosauras/application/sign_in/sign_in_bloc.dart';
import 'package:finosauras/domain/auth/repository/i_auth_repository.dart';
import 'package:finosauras/domain/core/error/api_failures.dart';
import 'package:flutter_test/flutter_test.dart';
import 'package:mocktail/mocktail.dart';

import '../../mocks/mock_auth_repository.dart';
import '../../mocks/mock_sign_in_dependencies.dart';

void main() {
  late SignInBloc signInBloc;
  late MockIAuthRepository mockAuthRepository;

  setUp(() {
    mockAuthRepository = MockIAuthRepository();
    signInBloc = SignInBloc(
      authRepository: mockAuthRepository,
      signupRepository: MockISignUpRepository(),
      pushNotificationService: MockPushNotificationService(),
    );
  });

  tearDown(() => signInBloc.close());

  group('SignInBloc', () {
    test('initial state is SignInState.initial()', () {
      expect(signInBloc.state, SignInState.initial());
    });

    test('phoneNumberChange updates state.phoneNumber', () {
      signInBloc.add(const SignInEvent.phoneNumberChange('9876543210'));
      expect(signInBloc.state.phoneNumber.getOrCrash(), '9876543210');
    });

    test('signInWithPhone emits failure when repository returns Left', () async {
      when(() => mockAuthRepository.signInWithPhone(
        phoneNumber: any(named: 'phoneNumber'),
        countryCode: any(named: 'countryCode'),
        isFromText: any(named: 'isFromText'),
      )).thenAnswer((_) async => Left(ApiFailure.serverError('Invalid')));

      signInBloc.add(const SignInEvent.signInWithPhone());
      await Future<void>.delayed(const Duration(milliseconds: 100));

      expect(signInBloc.state.authFailureOrSuccessOption.isSome(), true);
    });
  });
}
```

---

# 5. Mock Setup

- **Mocks (mocktail):** MockIHomeRepository, MockIAuthRepository, MockHomeDatasource, MockMarketTradeBloc, MockISignUpRepository, MockPushNotificationService. Add as needed: MockTradeRepository, MockHttpService, MockSearchRepository.
- **Fake API responses:** Use `test/fixtures/json/home_category_recommendation.json` and `test/test_utils/fake_data.dart` (fakeHomeRecommendationResponse, fakeTrendingNewsResponse, leftServerError, etc.).
- **Mock repository setup:** In BLoC tests, inject mock repository in constructor; in widget tests, use BlocProvider.value with a real BLoC that has mock repository, or a mock BLoC with when(() => mock.state).thenReturn(...).

---

# 6. Test Utilities

- **Test wrapper:** `test/test_utils/test_wrapper.dart` – MaterialApp with theme/locale.
- **pumpApp:** `test/test_utils/pump_app.dart` – pumpTestApp(tester, widget: …), pumpAndSettleTest.
- **Mock dependency injector:** `test/test_utils/mock_locator.dart` – placeholder for test GetIt overrides.
- **Test constants:** `test/test_utils/test_constants.dart` – pumpTimeout, testPhoneNumber, testCountryCode, testOtp, testTicker.
- **Fake data generators:** `test/test_utils/fake_data.dart` – fakeCmpEntity, fakeHomeRecommendationEntity, fakeHomeRecommendationResponse, fakeTrendingRecommendationEntity, fakeTrendingNewsResponse, fakeTrendingSectorResponse, leftServerError, leftPoorConnection.

---

# 7. CI Workflow

See `.github/workflows/flutter_test.yml`. Steps: checkout → Setup Java 17 → Install Flutter 3.24 → flutter pub get → flutter analyze → flutter test --coverage → coverage summary. **Coverage target 80%:** A step is added to parse coverage and fail the job if line coverage is below 80%.

---

# 8. Coverage Strategy

- **Minimum 80% line coverage** for the package (excluding generated `*.freezed.dart`, `*.g.dart`, `*.gr.dart`).
- Exclude: `lib/main.dart`, `lib/myApp.dart`, `lib/firebase_options.dart`, generated files; optionally `lib/locator.dart`.
- Cover: all BLoC event handlers, repository public methods, critical UI paths (login, home, trade).

---

# 9. Future Improvements

- Add **patrol** for integration tests if native interactions grow.
- Add **golden_toolkit** for design-system widgets.
- **Test build flavor** (e.g. `--dart-define=TEST_MODE=true`) to switch to mock API in integration.
- **Mutation testing** (e.g. mutator) on core BLoCs.
- **CI:** Upload coverage to Codecov/Coveralls; block merge on coverage drop.
- **Test naming:** Consistently use `group` + `test('should ... when ...')`.
- **Axon:** Once Dart is supported, use axon_flutter for symbol/context/impact queries to keep test plan aligned with codebase.

---

# 10. Advanced Testing

- **API contract:** Shared JSON fixtures + repository tests; optional Pact/Postman.
- **Offline:** Mock HttpService → ApiFailure.poorConnection(); assert BLoC failure state and UI message.
- **Error states:** Mock repository Left(ApiFailure.serverError('')); assert BLoC state and error UI.
- **Retry logic:** Unit test with mock that fails once then succeeds.
- **Loading states:** Assert isLoading true then false and data present after stub resolve.
- **Edge cases:** Empty list, null/optional fields in JSON, 401 → auth failure.
- **Null safety:** Strict analysis; tests pass with null safety on.
