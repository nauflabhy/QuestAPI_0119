package com.example.questapi.ui.theme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    //edit 1.1 : tambahkan parameter navigateToItemEntry
    navigateToItemEntry: () -> Unit,

    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel(factory =
        PenyediaViewModel.Factory)
) {
    val scrollBehavior = TopAppBarDefaults
        .exitUntilCollapsedScrollBehavior()
    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior
            .nestedScrollConnection),
        topBar = {
            SiswaTopAppBar(
                title = stringResource(DestinasiHome.titleRes),
                canNavigateBack = false,
                scrollBehavior = scrollBehavior
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                //edit 1.2 : event onClick
                onClick = navigateToItemEntry,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier.padding(dimensionResource(id =
                    R.dimen.padding_large))
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = stringResource(R.string
                        .entry_siswa)
                )
            }
        },
    ) { innerPadding ->
        HomeBody(
            statusUiSiswa = viewModel.listSiswa,
            retryAction = viewModel::loadSiswa,
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize()
        )
    }
}

@Composable
fun HomeBody(
    statusUiSiswa: StatusUiSiswa,
    //edit 2.3 tambahkan parameter onSiswaClick

    retryAction: () -> Unit,
    modifier: Modifier = Modifier
){
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ){
        when(statusUiSiswa){
            is StatusUiSiswa.Loading -> LoadingScreen()
            //edit 2.5 : tambahkan event onSiswaClick
            is StatusUiSiswa.Success -> DaftarSiswa(itemSiswa =
                statusUiSiswa.siswa,

                )
            is StatusUiSiswa.Error -> ErrorScreen(
                retryAction,
                modifier = modifier.fillMaxSize()
            )
        }
    }
}

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Image(
        modifier = modifier.size(200.dp),
        painter = painterResource(R.drawable.loading_img),
        contentDescription = stringResource(R.string.loading)
    )
}

