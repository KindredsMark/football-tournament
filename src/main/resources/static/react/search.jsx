const { useState } = React;


function SearchApp() {


    const [text, setText] = useState("");

    const [teams, setTeams] = useState([]);



    function searchTeams() {


        if(text.trim() === "") {

            setTeams([]);

            return;

        }


        fetch(
            "/api/teams/search?name=" + text
        )

            .then(response => response.json())

            .then(data => {

                setTeams(data);

            });


    }



    return (

        <div>


            <h4 className="mb-3">

                Cerca squadra

            </h4>



            <div className="input-group mb-4">


                <input

                    className="form-control"

                    type="text"

                    placeholder="Inserisci nome squadra"

                    value={text}

                    onChange={
                        e => setText(e.target.value)
                    }

                />



                <button

                    className="btn btn-primary"

                    onClick={searchTeams}

                >

                    Cerca

                </button>


            </div>




            {

                teams.length === 0 ?

                    (

                        <div className="alert alert-info">

                            Nessun risultato

                        </div>

                    )

                    :

                    (

                        <table className="table table-striped">


                            <thead className="table-dark">

                            <tr>

                                <th>Nome</th>

                                <th>Città</th>

                                <th>Anno fondazione</th>

                            </tr>

                            </thead>



                            <tbody>


                            {

                                teams.map(team => (

                                    <tr key={team.id}>


                                        <td>

                                            <a
                                                href={"/teams/" + team.id}
                                                className="text-decoration-none fw-bold">

                                                {team.name}

                                            </a>


                                        </td>


                                        <td>{team.city}</td>

                                        <td>{team.foundationYear}</td>


                                    </tr>


                                ))

                            }


                            </tbody>


                        </table>

                    )


            }


        </div>

    );


}



ReactDOM
    .createRoot(
        document.getElementById("root")
    )
    .render(
        <SearchApp />
    );